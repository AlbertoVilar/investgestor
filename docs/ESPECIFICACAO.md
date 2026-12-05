# InvestGestor | Especificação de produto e arquitetura
**Versão 0.1 — 05/12/2026 — proposta para validação**

## 1. Visão e limites
Plataforma web multiusuário de gestão e análise de investimentos, inspirada nas capacidades públicas do Investidor10. Identidade visual e implementação próprias. Cada usuário escolhe ativos, estratégias, parâmetros, metas, moeda de referência e carteiras. Nenhuma regra de investimento particular do fundador será regra global. O produto não executa ordens, não custodia dinheiro e não promete retornos. Prioridade: integridade contábil, privacidade, transparência e simplicidade. Começar com Brasil e expandir classes e mercados incrementalmente.

### Classificação das evidências
- **O**: capacidade observada em página pública do produto de referência, não prova de implementação interna.
- **P**: proposta do InvestGestor, sujeita à aprovação.
- **V**: exige investigação complementar, contratação, teste ou validação jurídica.
- Prioridades: **MVP**, **V1** (após MVP), **V2** (expansão). Nenhuma capacidade PRO foi testada em sessão autenticada. Não há acesso a código, banco ou API privada do concorrente.

## 2. Benchmark rastreável
| Capacidade observada | Fonte | Requisitos relacionados |
|---|---|---|
| Cadastro, registro manual, consolidação, histórico e posição | S1 | RF01–RF08 |
| Evolução patrimonial, distribuição e rentabilidade | S1, S2 | RF09–RF11 |
| Dividendos, JCP, agenda e acompanhamento de proventos | S1 | RF12–RF14 |
| Sincronização B3 autorizada, recurso PRO | S1, S3, S7 | RF15–RF16 |
| Ações, FIIs, ETFs, BDRs, renda fixa, cripto e ativos externos | S1, S2 | RF04, RF17–RF18 |
| Página do ativo: preço, fundamentos, histórico, dividendos, resultados | S4 | RF19–RF21 |
| Comparador, rankings e rastreador | S5, S6 | RF22–RF23 |
| Calculadoras e valor justo por Graham | S2, S4 | RF24 |
| Informações de IR e aplicativo móvel | S1, S2 | RF29–RF30 |

## 3. Requisitos funcionais e aceite
| ID | Prioridade / origem | Requisito e aceite mínimo |
|---|---|---|
| RF01 | MVP P/O | Criar conta, verificar e-mail, autenticar, sair, recuperar senha com token expirável e de uso único. Usuário bloqueado não acessa recursos privados. |
| RF02 | MVP P | Alterar perfil, preferências de idioma/moeda, zona e consentimentos. Exportar dados próprios; solicitar exclusão conforme política de retenção. |
| RF03 | MVP P | Criar, renomear e arquivar várias carteiras. Uma carteira pertence a um usuário. Usuário B não lê nem altera carteira A por URL, API ou exportação. |
| RF04 | MVP O/P | Catálogo comum de ações, FIIs, ETFs, BDRs e renda fixa; identificar instrumento por ID estável, mercado, moeda, ticker e histórico de ticker. Sem catálogo limitado aos ativos do fundador. |
| RF05 | MVP O | Cadastrar compra/venda por ativo, carteira, instituição, data, quantidade, preço, moeda e custos; prévia do impacto. Bloquear venda superior à posição histórica no escopo definido. |
| RF06 | MVP P | Corrigir ou estornar lançamento com trilha de auditoria. Reprocessar posição e histórico desde a data afetada; impedir estado inválido. |
| RF07 | MVP O | Mostrar quantidade, custo remanescente, preço médio, preço de referência e valor a mercado. Separar lucro realizado, não realizado e proventos. |
| RF08 | MVP P | Registrar depósito, retirada e transferência. Transferência interna não aumenta aportes consolidados; identificar contrapartida e impedir duplicação. |
| RF09 | MVP O | Dashboard por carteira e consolidado: posição, patrimônio, custo, fluxos externos, distribuição por ativo, classe, setor e instituição. Fonte e data-base visíveis. |
| RF10 | MVP O/P | Evolução patrimonial com snapshots ou reconstrução determinística, lacunas explícitas, sem inventar preços históricos. |
| RF11 | V1 O/P | Rentabilidade TWR e XIRR, com metodologia, benchmark e intervalos equivalentes; mostrar indisponibilidade quando faltarem dados. |
| RF12 | MVP O | Registrar provento manual, bruto, IR retido, líquido, tipo e data; separar previsto de recebido. |
| RF13 | V1 O/P | Eventos corporativos e proventos públicos, cálculo de direitos conforme data-base e quantidade elegível, revisão e reconciliação do recebimento. |
| RF14 | V1 O | Calendário, totais mensais e anuais, filtro por carteira e ativo; projeções claramente distintas de pagamentos confirmados. |
| RF15 | V1 P | Importar arquivo de negociações/movimentações B3 ou corretora: upload, validação, prévia, mapeamento, confirmação e relatório de inconsistências. Reimportar não duplica; operações legítimas idênticas não são descartadas indevidamente. |
| RF16 | V2 O/V | API B3 somente leitura após contrato, homologação e consentimento; sincronização incremental, revogação, status de última atualização, reconciliação. Nunca solicitar senha B3 no InvestGestor. |
| RF17 | MVP P | Renda fixa: título, emissor, aporte, indexador, taxa, vencimento, liquidez, amortizações e saldo manual datado. Projeção separada de saldo informado; sem prometer remuneração futura. |
| RF18 | V2 O/P | Mercados internacionais e cripto, moedas e câmbio históricos, negociação fracionária e rentabilidade na moeda do ativo e base. Expandir após validar provedores. |
| RF19 | V1 O/P | Página de ativo com preços históricos, dados cadastrais, demonstrações e indicadores por período e tipo de instrumento; fonte, unidade, data de publicação e atualização. |
| RF20 | V1 P | Ingestão DFP/ITR, identificação do emissor e instrumento, deduplicação, revisões, períodos comparáveis e dados consolidados versus individuais explícitos. |
| RF21 | V1 P | Indicadores setoriais versionados; distinguir lucro reportado/ajustado, LTM, anual, trimestral e indisponível. P/L não significativo quando lucro não positivo. |
| RF22 | V1 O | Comparar ativos da mesma classe por métricas e datas comparáveis; rankings com critério, período, universo e cobertura. |
| RF23 | V1 O | Rastreador com filtros configuráveis, valores ausentes tratados explicitamente, ordenação/paginação; salvar filtros por usuário. |
| RF24 | V1 O/P | Calculadoras financeiras e valuation (Bazin, Graham, múltiplos; FCD V2). Premissas, fórmulas, aplicabilidade e resultados reproduzíveis. Não impor preço-teto ou margem padrão como recomendação. |
| RF25 | MVP P | Lista de acompanhamento por usuário, anotações e alertas configuráveis de preço; no MVP radar visual, notificações V1 com deduplicação e opt-in. |
| RF26 | MVP P | Metas opcionais de patrimônio, renda, aportes e alocação, cada qual com valor, prazo e moeda; ausência de meta não impede uso. |
| RF27 | V1 P | Alocação desejada e simulador de rebalanceamento; usuário escolhe limites por classe/setor/ativo; não executar ordens. |
| RF28 | V1 P | Exportar operações e posições próprias em CSV; relatório de fontes e data-base. |
| RF29 | V2 O/V | Relatórios tributários por exercício e classe, operações comuns/day trade, custos, retenções e eventos; regras versionadas, revisão fiscal especializada antes da oferta. |
| RF30 | V2 O/P | Web responsiva desde MVP; aplicativo nativo/PWA somente se houver necessidade comprovada. |
| RF31 | V1 P | Administração de catálogo e ingestões com privilégios mínimos; sem acesso rotineiro a dados financeiros de usuários; suporte excepcional auditado e autorizado. |
| RF32 | V2 P/V | Planos e assinatura se comercialização for aprovada; permissões por capacidade, sem misturar pagamento com propriedade da carteira. |

## 4. Jornadas e telas
**Públicas**: início, busca/catálogo, detalhe do ativo (V1), comparador (V1), cadastro/login, termos e privacidade. **Privadas**: onboarding opcional → criar carteira → adicionar operação → ver posição e distribuição → acompanhar proventos/metas → importar dados → revisar divergências. Menu: Painel, Carteiras, Operações, Renda fixa, Proventos, Mercado, Radar, Metas, Importações, Configurações. Administrador: catálogo, saúde dos jobs, incidentes e trilha de acesso. Estado vazio com orientação; filtros persistentes por sessão; confirmação para ações irreversíveis; acessibilidade teclado, contraste e rótulos; layout original, sem reproduzir telas proprietárias.

## 5. Arquitetura MVC
Monólito Spring Boot, empacotado como uma aplicação e um PostgreSQL. Java 25 LTS e versão estável do Spring Boot compatível (confirmar versões oficiais antes de fixar). Maven Wrapper, Spring MVC, Thymeleaf, HTML/CSS/JS, Chart.js, Spring Data JPA, Jakarta Validation, Spring Security, Flyway, JUnit/Mockito/MockMvc/Testcontainers, Docker Compose e GitHub Actions. Escolhas de frontend e versões são propostas, não requisitos irrevogáveis. Sem microsserviços, CQRS, event sourcing ou arquitetura hexagonal obrigatória. Evitar dependências supérfluas.

Organizar por funcionalidade, com camadas simples dentro de cada pacote:
```
com.investgestor
  account/{controller,service,repository,model,dto}
  portfolio/{controller,service,repository,model,dto}
  transaction/{controller,service,repository,model,dto}
  market/{controller,service,repository,model,dto,integration}
  income/  fixedincome/  goals/  watchlist/  performance/
  imports/  fundamentals/  valuation/  admin/
  config/  shared/   # apenas utilidades verdadeiramente comuns
resources/{templates,static,db/migration}
```
Controller valida DTO e chama serviço; serviço aplica autorização, regras e `@Transactional`; repository consulta/persiste; model mantém invariantes locais. View recebe DTO de apresentação; não expor entidade JPA nem aceitar mass assignment. Post/Redirect/Get para formulários. `open-in-view=false`; paginação, projeções e fetch explícito. Interfaces pequenas para provedores externos quando houver necessidade de substituição. Sem interfaces espelho para todo service. Configurar timeout, retries limitados, backoff, cache e circuito de falhas conforme necessidade. Não manter chamada externa dentro de transação de longa duração. Migrações progressivas, `ddl-auto=validate` e PostgreSQL também nos testes de integração. Horário de mercado e calendário de negociação explícitos.

## 6. Modelo conceitual de dados
| Entidade | Escopo / campos-chave |
|---|---|
| User, Role | identidade, e-mail normalizado único, password hash, estado, preferências |
| Portfolio | owner_user_id, nome, moeda base, estado |
| Institution | catálogo de instituições; vínculo/conta opcional por usuário |
| Instrument, Issuer, TickerHistory | catálogo global; tipo, moeda, mercado, setor, identificador estável |
| Operation | portfolio_id, instrument_id, institution/account, trade_date, settlement_date opcional, tipo, qty, unit_price, fees, currency, source, status, versão |
| CashMovement, Transfer | carteira, moeda, valor, tipo, data, grupo de contrapartidas |
| Position | projeção reconstruível; quantidade, custo, versão; não é fonte primária |
| FixedIncomeHolding, ValuationSnapshot | carteira, contrato, parâmetros, saldo e data-base |
| CorporateEvent, IncomeEntry | evento global e direito/recebimento privado; bruto, imposto, líquido, datas, fonte |
| PriceQuote, FxRate, BenchmarkSeries | global; data/hora, valor, provedor, moeda, status, qualidade |
| FinancialStatement, FundamentalMetric | emissor, período, versão, unidade, fonte, metodologia |
| PortfolioSnapshot | carteira, data, valores, cobertura, versão do cálculo |
| Goal, WatchlistItem, ValuationScenario | configuração privada, parâmetros, versão, data |
| ImportBatch, ImportRow, IntegrationConsent | usuário/carteira, origem, hash, chave externa, estado, erros e auditoria |
| AuditEntry | ator, ação, recurso, timestamp, correlation ID; sem segredos |

FKs, unicidade e índices conforme consultas; índices por carteira/data/ativo e origem/chave externa. Proibir exclusões em cascata que apaguem histórico financeiro inadvertidamente. Valores monetários e quantidades `BigDecimal` / `NUMERIC` com escala definida por contrato; nunca float/double para valores de registro. Política de arredondamento explícita; exibir BRL com duas casas sem truncar custo interno. Timestamp UTC para eventos técnicos, LocalDate para datas de pregão e pagamento. Concorrência: lock/versionamento ou serialização da atualização da posição; teste de duas vendas concorrentes. Isolamento por ownership em todas as consultas privadas; identificador público imprevisível não substitui autorização.

## 7. Contratos financeiros mínimos
- Compra: custo novo = custo anterior + quantidade × preço + custos diretamente atribuíveis. PM = custo novo / quantidade nova. Exemplo: 10 × 20 + taxa 2, depois 5 × 24 + taxa 1 = custo 323, quantidade 15, PM 21,533333… . Venda de 4 a 30 com taxa 1: receita líquida 119; custo baixado 86,133333…; resultado 32,866666…; posição 11 e custo 236,866666… . PM remanescente não muda. Separar cálculo gerencial de fiscal.
- Venda não é retirada externa; provento é rendimento interno; aporte externo não é lucro. Saldo de caixa se habilitado inclui operações e proventos; evitar dupla contagem ao consolidar. Escopo de PM (carteira/conta e consolidado) definido e documentado; base tributária distinta.
- Desdobramento 1:2 dobra quantidade e divide PM por dois; custo total preservado. Grupamentos, frações, bonificações e amortizações demandam regras próprias. Ticker alterado não cria nova posição. Datas retroativas provocam recálculo ordenado por data e sequência estável; dados insuficientes não se convertem em zero.
- Patrimônio = posições marcadas + caixa + saldos de renda fixa; converter moeda na data pertinente. Sem preço, exibir cobertura incompleta. Preço antigo marcado como desatualizado. Não misturar preços ajustados e eventos registrados no cálculo.
- TWR: encadear retornos de subperíodos delimitados por fluxos externos, com convenção de horário declarada. Se não houver avaliações suficientes, não chamar aproximação de TWR exato. XIRR: fluxos datados do investidor (aportes negativos, retiradas positivas e valor final positivo), base 365, tratar inexistência ou multiplicidade de raízes; testes com exemplos conhecidos. Benchmark no mesmo período e moeda; retorno total inclui proventos sem duplicá-los.
- Valuation: Graham sqrt(22,5 × LPA × VPA) somente com entradas positivas e método aplicável; Bazin = provento anual sustentável / yield requerido (>0). Teto = justo × (1 − margem); ideal = teto × (1 − desconto adicional) quando escolhido. FCD V2: fluxos explícitos, WACC coerente com moeda e inflação, g < WACC, ponte EV → equity, dívida líquida e ajustes sem duplicidade. Exibir intervalos e sensibilidade; cenários não são recomendações. Não usar lucro extraordinário como recorrente sem reconciliação.

## 8. Dados e integrações
| Origem candidata | Finalidade | Gate de produção |
|---|---|---|
| CVM DFP/ITR (S8/S9) | balanços públicos, históricos e versões | validar esquema, termos, mapeamento, unidade e revisão |
| B3 arquivos do próprio usuário | operações, posições e eventos | obter amostras anonimizadas, validar layouts e limites |
| B3 API (S7/S10) | sincronização autorizada | licença, homologação, consentimento, custo e cobertura; D-1 conforme endpoint |
| Provedor de cotações (ex. BRAPI) | preços/histórico/eventos | prova de conceito, quota, disponibilidade, licenças de exibição/redistribuição comercial |
| BCB SGS e provedores licenciados | benchmarks, inflação, câmbio | confirmar séries, calendário, metodologia e direitos de uso |
| RI dos emissores | contextualização e ajustes | proveniência e revisão, sem copiar relatórios integrais |

Dados públicos não significam permissão irrestrita de redistribuição. Não fazer scraping do Investidor10 para alimentar o produto, não acessar endpoints privados, não burlar login, rate limits ou paywalls. Benchmark por documentação pública e observação autorizada. Fonte de mercado única compartilhada entre usuários, cache por instrumento/período; nunca consultar o mesmo ativo uma vez por usuário. Jobs idempotentes, lock para concorrência, métricas de cobertura e data da última coleta. Importações assíncronas quando grandes; fila em banco ou mecanismo simples inicialmente. Validar tamanho/tipo/estrutura de uploads, limitar ZIP inflado, não executar macros, proteger exportação CSV contra fórmulas. Arquivos brutos privados, retenção definida.

## 9. Requisitos não funcionais e segurança
- RNF01: autenticação Spring Security com hash adaptativo, cookies Secure/HttpOnly/SameSite adequados, sessão rotacionada, CSRF, TLS em produção, limitação de tentativas; MFA para administrador antes de lançamento público.
- RNF02: autorização centralizada por recurso e proprietário, deny-by-default, DTOs e proteção contra IDOR, XSS, SQL injection e uploads maliciosos. Testar leitura/escrita/exportação/importação cruzada, inclusive IDs de operações filhas. Logs não contêm CPF, tokens ou dados patrimoniais completos.
- RNF03: LGPD (S11): mapa de dados/finalidades, base legal, minimização, política de retenção/exclusão, direitos, subprocessadores, gestão de incidentes; revisão jurídica antes de abertura pública. CPF não obrigatório no MVP. Segredos em variáveis/secret store, nunca commit.
- RNF04: metas iniciais propostas para beta: p95 de telas privadas < 1 s com dados em cache e carga de referência de 50 sessões simultâneas, medido em ambiente definido; não incluir dependência externa lenta no caminho crítico. Paginar históricos. Não prometer SLA antes de medir.
- RNF05: backup criptografado diário e teste de restauração; RPO inicial 24 h, RTO inicial 4 h (metas propostas); procedimento de rollback e restauração isolada. Monitorar HTTP 5xx, latência, pool, jobs, atraso dos dados, espaço em disco e erros de importação. Actuator restrito.
- RNF06: WCAG 2.2 AA como objetivo, navegação por teclado, feedback de erro acessível e responsividade. Interface pt-BR, formatação localizada, sem depender de cor para status.
- RNF07: CI executa build, testes unitários e integração PostgreSQL, lint/análise de dependências e secret scan. Não mascarar testes falhos; versões fixadas e upgrades revisados. Ambientes dev/test/prod separados; fixtures sintéticas; não copiar produção para dev.
- RNF08: revisão de escopo regulatório (S12) antes de vender análise de valores mobiliários ou oferecer orientação personalizada; aviso educacional sozinho não elimina obrigações. Começar com gestão, dados e ferramentas de cálculo controladas pelo usuário, sem carteiras recomendadas ou sinais de compra/venda publicados.

## 10. Roadmap, gates e definição de pronto
| Etapa | Entrega | Gate |
|---|---|---|
| E0 Discovery | requisitos validados, ADRs, protótipo, amostras de extratos e licenças avaliadas | aprovação do escopo e decisões pendentes; sem implementação prematura |
| E1 Foundation | projeto, CI, Flyway, auth, ownership e carteiras | testes com dois usuários, autenticação e migrações PostgreSQL |
| E2 Ledger | catálogo, compra/venda, correções, caixa, PM, posição | casos financeiros, replay, concorrência e isolamento aprovados |
| E3 MVP | dashboard, renda fixa manual, proventos manuais, radar/metas configuráveis | fluxo E2E, reconciliação, exportação básica se aprovada, backup/restore |
| E4 Market | provedor de cotações, histórico, cache, eventos, importação B3 arquivo | testes com amostras e duplicatas, contrato de dados, cobertura e falhas |
| E5 Research | CVM, indicadores, comparador/rastreador, calculadoras, TWR/XIRR | golden datasets, rastreabilidade, revisão metodológica e legal |
| E6 Beta público | privacidade, deploy, observabilidade, suporte, segurança e carga | revisão segurança/LGPD, recuperação, licenças e aceite do responsável |
| E7 Expansão | B3 oficial, internacional, tributário, mobile/planos se aprovados | gates separados de custos, compliance e produto |

DoD por tarefa: requisitos e critérios mapeados, código pequeno e revisável, testes positivos/negativos, migration quando necessária, dados sintéticos, documentação de decisões, comandos/resultados reais, limitações explícitas. Não fazer push/PR/merge/deploy sem autorização. Não alterar arquitetura aprovada silenciosamente.

## 11. Pendências para aprovação
1. Nome e identidade; marca/domínio disponíveis não verificados.
2. Thymeleaf versus SPA; proposta Thymeleaf para MVP.
3. Cadastro aberto no beta ou por convite; política de recuperação e verificação de e-mail.
4. Contabilidade de caixa completa no MVP e regras de transferência entre carteiras/corretoras; validar com extratos reais anonimizados.
5. Provedor de preços e direito de uso comercial; orçamento e frequência.
6. Precisão/escopo de renda fixa, eventos societários e tributação; escolher recortes por classe.
7. Hospedagem, política de retenção, suporte, termos e modelo comercial; custos não cotados.
8. Validação das telas autenticadas do Investidor10: apenas navegação autorizada pelo usuário, sem registrar credenciais ou coletar dados de terceiros. Não é bloqueio para MVP independente.

## 12. Fontes consultadas em 05/12/2026
- S1 — Investidor10, gerenciador de carteira: https://investidor10.com.br/conteudo/gerenciador-de-carteira-de-investimentos-investidor10-como-funciona-e-quais-recursos-oferece-121429/
- S2 — Investidor10, visão geral da plataforma: https://investidor10.com.br/conteudo/investidor10-o-que-e-a-plataforma-como-funciona-e-quais-recursos-oferece-aos-investidores-120727/
- S3 — Investidor10, suporte: https://investidor10.com.br/suporte/
- S4 — página de ativo de referência: https://investidor10.com.br/acoes/vale3/
- S5 — comparador: https://investidor10.com.br/comparador-ativos/
- S6 — rankings e rastreador: https://investidor10.com.br/conteudo/rankings-do-investidor10-encontre-e-compare-ativos-por-indicadores-122006/
- S7 — B3, integrações: https://b3.com.br/pt_br/produtos-e-servicos/central-depositaria/canal-com-investidores/integracoes-da-area-do-investidor-apis/
- S8 — CVM DFP: https://dados.cvm.gov.br/dataset/cia_aberta-doc-dfp
- S9 — CVM ITR: https://dados.cvm.gov.br/dataset/cia_aberta-doc-itr
- S10 — B3 Developers: https://developers.b3.com.br/apis/api-area-do-investidor?sort=newest
- S11 — LGPD: https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709compilado.htm
- S12 — CVM, atividade de analista: https://www.gov.br/cvm/pt-br/assuntos/regulados/consultas-por-participante/analistas-de-valores-mobiliarios
- S13 — Codex skills: https://developers.openai.com/plugins/concepts/skills

As fontes comprovam capacidades anunciadas, não algoritmos internos, licenças de terceiros, telas autenticadas ou paridade integral. Documento inicial, não auditoria jurídica nem implementação pronta.
