# IG-DISCOVERY-01 — Revisão de Discovery
**Data:** 2026-12-05
**Estado:** pronto para aprovação do Reviewer; validação do harness concluída; validação de mercado/licenças/legal parcial.

## Escopo e método
Revisei integralmente AGENTS.md, README.md, docs/ESPECIFICACAO.md e as três skills em .agents/skills/: product-discovery, mvc-delivery e financial-quality. Todos estão presentes. O harness exige Discovery sem implementação, evidências rastreáveis, lacunas, critérios de aceite, ownership em toda entidade privada e integridade financeira/auditoria.

A investigação pública foi realizada em 2026-12-05 sem login nem acesso a dados privados. Foram consultadas páginas públicas do Investidor10, documentação da B3, datasets CVM, preços/termos da brapi e fontes oficiais brasileiras. A observação comprova somente o que está descrito ou visível publicamente, não a implementação interna nem a qualidade/contrato do produto. Nenhum código foi implementado.

## Resultado
- Produto geral e multiusuário preservado: carteiras, estratégias, metas, preferências e critérios por usuário; nada pessoal do proprietário vira regra global.
- Arquitetura proposta segue monólito MVC em camadas, Controller → Service → Repository → Model/DTO. Java/Spring/Thymeleaf permanece decisão, não requisito funcional. Evitar microsserviços e abstrações sem necessidade.
- Corte recomendado do MVP: conta/isolamento, carteira, catálogo mínimo, operações compra/venda, posição reconstruível, provento manual, auditoria; renda fixa manual opcional conforme decisão de caixa. Adiar B3, cotações pagas, rankings, fiscal, cripto/internacional, recomendação e assinatura.
- Navegação pública do benchmark separa classes de ativos, proventos, ferramentas e descoberta. Fluxo observado: rankings → comparador → rastreador → detalhe; usar como evidência funcional, sem copiar visual ou nomes.
- Ledger: livro de operações é fonte primária; posições/snapshots são projeções reconstruíveis. Aportes, retiradas, transferências, vendas, eventos e proventos têm semânticas distintas. Definir caixa e unidade do preço médio antes de codificar.
- Dados CVM DFP/ITR indicam licença ODbL e atualizações com reapresentações. Ainda é necessário revisar obrigações e esquema. Dados de cotação têm gate separado de contrato, exibição/redistribuição, cobertura, atraso e custo.
- B3: catálogo oficial diz que APIs da Área do Investidor são B2B; endpoints observados trazem posição, movimentação, negociação e eventos D-1. Futura integração exige contrato, consentimento e homologação; nunca pedir senha B3.
- Carteira básica do benchmark é descrita como gratuita e integração/análise como PRO. A matriz completa de planos não foi auditada; não presumir paridade ou política própria de monetização.
- Sem orientação personalizada, carteiras recomendadas ou sinais de compra/venda até parecer jurídico. Aviso educacional não basta para decidir enquadramento.

## Evidências preservadas e acrescentadas
A especificação inicial e suas fontes S1–S13 foram preservadas. Evidências consultadas nesta revisão:
- [Gerenciador de Carteira — Investidor10](https://investidor10.com.br/conteudo/gerenciador-de-carteira-de-investimentos-investidor10-como-funciona-e-quais-recursos-oferece-121429/): consolidação, evolução, distribuição, preço médio, proventos, classes e integração B3; a página diz que o gerenciador é gratuito e lista extras PRO.
- [Suporte Investidor10](https://investidor10.com.br/suporte/): fluxo compra/venda, preço histórico editável, edição de lançamentos, B3 exclusiva PRO, atraso de sincronização e limitações históricas/divergências relatadas pelo suporte.
- [Rankings](https://investidor10.com.br/conteudo/rankings-do-investidor10-encontre-e-compare-ativos-por-indicadores-122006/): rankings por classe e indicador, favoritos/colunas e distinção entre ranking, comparador e rastreador.
- [Comparador público](https://investidor10.com.br/comparador-ativos/): compara até cinco ativos, períodos de rentabilidade e indicadores lado a lado. A cobertura descrita varia; confirmar antes de prometer equivalência.
- [Página VALE3](https://investidor10.com.br/acoes/vale3/): navegação de cotação, indicadores, dividendos, comparação e resultados; exemplo de valuation, eficiência, endividamento e crescimento com referências setoriais.
- [Catálogo APIs B3](https://developers.b3.com.br/apis/api-area-do-investidor): B2B, autorização, posição, movimentação, negociação e eventos provisionados, alguns D-1.
- [CVM DFP](https://dados.cvm.gov.br/dataset/cia_aberta-doc-dfp) e [CVM ITR](https://dados.cvm.gov.br/dataset/cia_aberta-doc-itr): ODbL indicada, dados financeiros e reapresentações semanais nos datasets.
- [Preços brapi](https://brapi.dev/pricing), [uso comercial](https://brapi.dev/faq/posso-usar-a-brapi-para-construir-um-app-comercial-ou-para-minha-empresa) e [termos](https://brapi.dev/legal/terms-of-use): preço/limites/atraso publicados variam por plano; termos restringem revenda/redistribuição/sublicenciamento. Candidata a PoC, não aprovada para produção.
- [LGPD — texto oficial](https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709compilado.htm) e [CVM — analistas](https://www.gov.br/cvm/pt-br/assuntos/regulados/consultas-por-participante/analistas-de-valores-mobiliarios): fontes para revisão jurídica, não substituem parecer.

## Revisão da análise inicial
1. Especificar classes em etapas e indicadores por classe/setor; não tratar métricas como universais.
2. Adicionar navegação e descoberta como requisitos explícitos: “Minha carteira” e “Explorar ativos” são jornadas relacionadas, mas diferentes.
3. Separar dados societários CVM de market data pago e suas respectivas licenças.
4. Não presumir integração com corretora: a página de suporte consultada distingue arquivos/lançamentos de sincronização B3.
5. Correções financeiras devem ser auditáveis; não apagar transações. Importação precisa ser idempotente sem colapsar operações idênticas legítimas.
6. Distinguir provento previsto, provisionado e recebido.
7. Reduzir o MVP ao ledger confiável; pesquisa pública espera fornecedor, metodologia e direitos validados.
8. Tratar dashboard, exportação, arquivos e APIs como superfícies de autorização e privacidade.

## Lacunas
- PENDENTE: objetivo principal do MVP; recomenda-se gestão de carteira privada.
- PENDENTE: convite ou cadastro aberto, domínio, suporte, retenção e recuperação de conta.
- PENDENTE: caixa completo, escopo de PM, transferências por carteira/conta; buscar amostras anonimizadas.
- PENDENTE: classes do MVP e fonte de catálogo; sugere-se Brasil selecionado e renda fixa manual.
- PENDENTE: cotação, eventos, benchmarks, FX, custo e direitos comerciais.
- PENDENTE: métodos de rentabilidade e critérios para períodos incompletos.
- PENDENTE: política gratuita/premium própria, hospedagem e custos operacionais.
- PENDENTE: parecer LGPD, licença de dados e fronteira entre ferramenta e análise profissional.
- PENDENTE: regras setoriais, janelas LTM/anual/trimestral e dados consolidados versus individuais.

## Gate
Discovery está documentado para revisão. O harness foi validado pela verificação de presença e leitura integral dos arquivos. Produto, custos, licenças e legal seguem parciais conforme pendências; não declaro esses gates concluídos. A próxima etapa depende de aprovação do Reviewer e não constitui autorização de implementação.

## Aditivo — autorização para a fundação técnica
Após esta revisão, o Product Owner encaminhou IG-FOUNDATION-01 no chat de diretrizes e autorizou o bootstrap, a criação do repositório público, os commits iniciais e o push. A stack aprovada e o caminho local são registrados em DECISIONS.md. A implementação inicial cobre conta/carteira; email verification, recuperação de senha, operações financeiras e demais módulos permanecem próximos incrementos, não declarados concluídos.
