// Biblioteca Escolar — lógica da interface
const $ = (id) => document.getElementById(id);

async function api(url, opt) {
  const r = await fetch(url, opt);
  if (!r.ok) {
    const e = await r.json().catch(() => ({}));
    throw new Error(e.erro || 'Erro na requisição');
  }
  return r.status === 204 ? null : r.json();
}

function msg(texto, ok = true) {
  const el = $('msg');
  el.textContent = texto;
  el.className = ok ? 'ok' : 'erro';
}

async function carregar() {
  const [alunos, acervo, emprestimos, ocorrencias] = await Promise.all([
    api('/api/alunos'),
    api('/api/acervo'),
    api('/api/emprestimos'),
    api('/api/ocorrencias'),
  ]);

  $('sAlunos').textContent = alunos.length;
  $('sAcervo').textContent = acervo.length;
  $('sEmp').textContent = emprestimos.filter((e) => e.statusEmprestimo === 'ATIVO').length;
  $('sOco').textContent = ocorrencias.length;

  $('selAluno').innerHTML = alunos
    .map((a) => `<option value="${a.idAluno}">${a.nome} (${a.matricula})</option>`)
    .join('');
  $('selItem').innerHTML = acervo
    .map((i) => `<option value="${i.idItem}">${i.titulo} — disp. ${i.quantidadeDisponivel ?? 0}</option>`)
    .join('');

  $('tbAlunos').innerHTML = alunos
    .map((a) => `<tr><td>${a.nome}</td><td>${a.turma || ''}</td></tr>`)
    .join('');
  $('tbAcervo').innerHTML = acervo
    .map((i) => `<tr><td>${i.titulo}</td><td>${i.quantidadeDisponivel ?? 0}/${i.quantidadeTotal ?? 0}</td></tr>`)
    .join('');
  $('tbEmp').innerHTML = emprestimos
    .map((e) => `<tr>
      <td>${e.aluno?.nome || ''}</td>
      <td>${e.item?.titulo || ''}</td>
      <td>${e.dataDevolucaoPrevista || ''}</td>
      <td>${e.statusEmprestimo}</td>
      <td>${e.statusEmprestimo === 'ATIVO' ? `<button onclick="devolver(${e.idEmprestimo})">Devolver</button>` : ''}</td>
    </tr>`)
    .join('');
  $('selEmp').innerHTML = emprestimos
    .map((e) => `<option value="${e.idEmprestimo}">${e.aluno?.nome || ''} — ${e.item?.titulo || ''}</option>`)
    .join('');
  $('tbOco').innerHTML = ocorrencias
    .map((o) => `<tr>
      <td>${o.tipo}</td>
      <td>R$ ${Number(o.valorMulta || 0).toFixed(2)}</td>
      <td>${o.statusPagamento}</td>
      <td>${o.statusPagamento === 'PENDENTE'
        ? `<button onclick="pagar(${o.idOcorrencia},'PAGO')">Pagar</button>
           <button onclick="pagar(${o.idOcorrencia},'ISENTO')">Isentar</button>`
        : ''}</td>
    </tr>`)
    .join('');
}

async function devolver(id) {
  try {
    await api(`/api/emprestimos/${id}/devolver`, { method: 'POST' });
    msg('Devolução registrada!');
    carregar();
  } catch (e) {
    msg(e.message, false);
  }
}

function ligarFormulario(id, url, converter) {
  $(id).addEventListener('submit', async (e) => {
    e.preventDefault();
    const dados = Object.fromEntries(new FormData(e.target));
    try {
      await api(url, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(converter ? converter(dados) : dados),
      });
      e.target.reset();
      msg('Salvo com sucesso!');
      carregar();
    } catch (err) {
      msg(err.message, false);
    }
  });
}

async function pagar(id, status) {
  try {
    await api(`/api/ocorrencias/${id}/pagamento`, {
      method: 'PATCH',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ statusPagamento: status }),
    });
    msg(status === 'PAGO' ? 'Multa marcada como paga!' : 'Multa isentada!');
    carregar();
  } catch (e) {
    msg(e.message, false);
  }
}

ligarFormulario('fOco', '/api/ocorrencias', (d) => ({
  idEmprestimo: +d.idEmprestimo,
  tipo: d.tipo,
  descricao: d.descricao,
  valorMulta: +d.valorMulta,
}));
ligarFormulario('fAluno', '/api/alunos');
ligarFormulario('fAcervo', '/api/acervo', (d) => ({
  ...d,
  quantidadeTotal: +d.quantidadeTotal,
  quantidadeDisponivel: +d.quantidadeTotal,
}));
ligarFormulario('fEmp', '/api/emprestimos', (d) => ({
  idAluno: +d.idAluno,
  idItem: +d.idItem,
  dias: +d.dias,
}));

carregar().catch((e) => msg(e.message, false));
