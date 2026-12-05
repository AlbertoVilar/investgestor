# Fontes de dados, custos e licenças
Data-base da consulta: 2026-12-05. “Público” não significa automaticamente redistribuível, gratuito em volume ou adequado a um produto comercial. Custos publicados podem mudar; confirmar contrato antes de decisão de compra.

| ID | Fonte / dados | Uso possível | Evidência, atualização e custo | Licença / risco | Estado e próximo gate |
|---|---|---|---|---|---|
| DS-01 | CVM DFP | demonstrações anuais, histórico, indicadores de emissor | dataset público; página informa DFP e arquivos com reapresentações semanais; sem preço de API apresentado | página indica ODbL; revisar atribuição, compartilhamento/derivados e limites de uso; validar esquema | PROPOSTO; dicionário e amostra antes de ingestão |
| DS-02 | CVM ITR | demonstrações trimestrais | dataset público; reapresentações semanais e dados desde anos anteriores | ODbL indicada; esquema, revisão e consolidadas/individuais devem ser preservados | PROPOSTO; mapear versões e períodos |
| DS-03 | B3 API Área do Investidor | posição, movimentação, negociação e eventos provisionados autorizados | catálogo atual descreve acesso B2B; certos endpoints D-1; página não expõe custo completo na listagem | contrato/licença, homologação, onboarding, consentimento, minimização e revogação; não obter senha B3 | PENDENTE V2; cotação formal e PoC |
| DS-04 | Arquivos do investidor B3/corretoras | importar transações e conciliar | layout depende do arquivo e da instituição; custo de licença não determinado | autorização do usuário, formato/tamanho, retenção e dados pessoais; layouts variam | PENDENTE V1; recolher amostras anonimizadas |
| DS-05 | brapi | cotação, histórico, proventos, fundamentos e BCB conforme plano | página de preço consultada publica Gratuito, Startup e Pro, limites, atraso e frequência; Startup mostrado a R$99,99/mês equivalente anual e Pro R$116,66/mês equivalente anual na consulta; preço muda | termos restringem revenda/redistribuição/sublicenciamento; FAQ alerta que produtos regulados/redistribuição podem requerer licenças adicionais. Uso comercial da API não equivale a licença de redistribuição irrestrita | Apenas candidata a PoC; obter confirmação escrita da licença para display/redistribuição e estimar uso/cache |
| DS-06 | BCB/SGS | macro séries, inflação, indicadores e benchmarks possíveis | séries estatísticas públicas e ferramentas de consulta; custo/licenciamento de uso em produto precisa validar por conjunto | origem e metodologia devem acompanhar série; conferir termos, frequência/calendário e endpoints | PENDENTE; especificar cada série usada |
| DS-07 | Cotações FX/mercados externos | converter patrimônio e retorno para moeda-base | fonte e cobertura ainda não escolhidas; custo desconhecido | horário, fechamento, feriados, atraso e direitos de redistribuição variam | PENDENTE V2; comparar fornecedores |
| DS-08 | Provedores de market data/B3 direto | cotação e dados históricos de mercado | orçamento não obtido; APIs B3 e produtos de dados têm políticas comerciais específicas; não usar valor antigo estimado como cotação | uso de display versus redistribuição; contrato e classificação de usuário final são gates | PENDENTE; solicitar preço/cobertura/uso |
| DS-09 | RI dos emissores / fatos relevantes | confirmar eventos, resultados e documentos originais | acesso público variado, sem SLA comum | respeitar copyright, não copiar relatórios proprietários integralmente; guardar URL e data | Complementar, com revisão |
| DS-10 | Investidor10 | benchmark de função/navegação | páginas de acesso público consultadas; nenhum endpoint privado ou scrape | não usar para alimentar InvestGestor, não copiar código, identidade visual ou conteúdo | Somente pesquisa manual e registro de evidência |
| DS-11 | Benchmark CDI/IPCA e séries históricas | contextualizar performance | fonte primária e instrumento de retorno total ainda precisam ser selecionados | comparar mesma moeda, período e convenção; licença e método identificados | PENDENTE junto com RF11 |

## Regras de integração recomendadas
1. Armazenar instrumento, fornecedor, campo/unidade, timestamp/data-base, período, moeda, status de qualidade, licença e versão/metodologia de cada dado.
2. Cotação é compartilhada/cacheada por instrumento e período; não consultar uma vez por usuário. Ledger e autenticação continuam operando quando fornecedor cai.
3. Definir expiração e exibir atraso; preço desatualizado não se apresenta como atual.
4. Importações e atualizações são idempotentes e rastreáveis; guardar versão de reapresentação em vez de sobrescrever silenciosamente.
5. Dados ausentes ou inválidos permanecem indisponíveis, nunca são preenchidos como zero.
6. Não coletar credenciais de corretora/B3. Consentimento por escopo, status, revogação e data devem ser explícitos.
7. Validar licença antes de armazenar, exibir, exportar, cachear ou redistribuir. Arquivo público aberto e API de mercado são regimes distintos.
8. Custos e limites devem ser cotados contra carga esperada, frequência, usuários e obrigações comerciais. Nenhum valor desta tabela é compromisso de custo permanente.

## Fontes públicas principais
- CVM: [DFP](https://dados.cvm.gov.br/dataset/cia_aberta-doc-dfp), [ITR](https://dados.cvm.gov.br/dataset/cia_aberta-doc-itr)
- B3: [catálogo Área do Investidor](https://developers.b3.com.br/apis/api-area-do-investidor); [integrações da Área do Investidor](https://www.b3.com.br/pt_br/produtos-e-servicos/central-depositaria/canal-com-investidores/integracoes-da-area-do-investidor-apis/)
- brapi: [preços](https://brapi.dev/pricing), [FAQ de uso comercial](https://brapi.dev/faq/posso-usar-a-brapi-para-construir-um-app-comercial-ou-para-minha-empresa), [termos](https://brapi.dev/legal/terms-of-use)
- BCB: [portal SGS](https://www3.bcb.gov.br/sgspub/)
- Legal: [LGPD](https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709compilado.htm)
