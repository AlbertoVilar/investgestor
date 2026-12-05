# Matriz de funcionalidades — InvestGestor
Data-base de pesquisa: 2026-12-05. Estados:
- **CONFIRMADO**: há evidência pública verificável da função na referência ou fonte oficial. Não afirma qualidade nem arquitetura interna.
- **INFERIDO**: dedução funcional ou de navegação a partir do que foi observado.
- **PROPOSTO**: requisito específico do InvestGestor ainda sujeito à aprovação.
- **PENDENTE**: depende de investigação, contrato, decisão ou validação externa.

Prioridades: P0 decisão/gate; MVP; V1 depois do MVP; V2 expansão. Cada requisito tem critério mínimo e dependência; detalhes completos estão em BACKLOG.md.

| ID | Função / requisito | Classe | Estado | Prioridade | Critério de aceite resumido | Dependências / evidência |
|---|---|---|---|---|---|---|
| RF01 | Conta, verificação, autenticação e recuperação | Conta | PROPOSTO | MVP | token único expirável; bloqueado sem acesso privado | política de beta/email; AGENTS |
| RF02 | Perfil, preferências, consentimentos, exportação e exclusão | Conta/privacidade | PROPOSTO | MVP | exporta só dados do titular; exclusão segue retenção aprovada | LGPD, retenção |
| RF03 | Carteiras privadas multiusuário | Carteira | PROPOSTO | MVP | A/B não lê/escreve carteira nem IDs filhos por API, URL ou export | ownership deny-by-default |
| RF04 | Catálogo e histórico de ticker | Ativos | PROPOSTO | MVP | ID estável, classe, mercado, moeda e ticker histórico | fechar universo do MVP |
| RF05 | Registro de compra e venda | Operações | CONFIRMADO | MVP | preço editável, custos e prévia; excesso de venda rejeitado | Suporte Investidor10; catálogo |
| RF06 | Correção, estorno e replay auditável | Operações | PROPOSTO | MVP | motivo/autor/histórico; posição recalculada deterministicamente | ledger |
| RF07 | Posição, preço médio, custo e resultados | Carteira | CONFIRMADO | MVP | realizado, não realizado e proventos separados; preço ausente não zero | Página gerenciador; financial contracts |
| RF08 | Depósitos, retiradas e transferências | Caixa | PROPOSTO | MVP/P0 | transferência interna não infla aporte nem duplica patrimônio | decidir caixa e escopo PM |
| RF09 | Dashboard consolidado, distribuição e proveniência | Carteira | CONFIRMADO | MVP | dados por ativo/classe/setor/instituição, fonte e data-base | carteira pública |
| RF10 | Série histórica patrimonial | Carteira | CONFIRMADO | MVP | lacunas e cobertura explícitas; não inventar preço | carteira pública; histórico de dados |
| RF11 | TWR, XIRR e benchmarks | Performance | PROPOSTO | V1 | método, período/moeda e indisponibilidade apresentados | fluxos e séries válidos |
| RF12 | Provento bruto, imposto, líquido, esperado/recebido | Proventos | CONFIRMADO | MVP | provisionado não se confunde com efetivamente recebido | carteira pública |
| RF13 | Eventos e direito por data-base | Proventos/eventos | PROPOSTO | V1 | fonte, elegibilidade e reconciliação auditáveis | fornecedor e regras corporativas |
| RF14 | Agenda e totais por período | Proventos | CONFIRMADO | V1 | filtros por carteira/ativo e previsto distinto de pago | carteira pública |
| RF15 | Importação de arquivos B3/corretora | Importação | PENDENTE | V1 | preview/erros/confirmar; reimport idempotente e transações iguais preservadas | layouts anonimizados |
| RF16 | Integração B3 autorizada | Integração | PENDENTE | V2 | read-only, revogável, estado D-1 e reconciliado; sem senha B3 | cliente B2B, contrato, consentimento, homologação |
| RF17 | Renda fixa manual | Renda fixa | PROPOSTO | MVP | valor projetado separado do saldo informado, datado | regras por indexador |
| RF18 | Mercados externos, cripto e FX | Ativos | PENDENTE | V2 | valor/moeda e retorno base coerentes, custos e proveniência | fontes e regras |
| RF19 | Detalhe do ativo, histórico, indicadores e demonstrações | Pesquisa | CONFIRMADO | V1 | fonte, unidade, período e atualização visíveis | página VALE3; dados CVM/preço |
| RF20 | Ingestão CVM DFP/ITR | Fundamentos | PROPOSTO | V1 | reapresentação/versionamento, mapeamento e consolidação claros | ODbL, esquema e identidade |
| RF21 | Métricas por classe/setor e período | Fundamentos | PROPOSTO | V1 | fórmula e janela versionadas; P/L inaplicável sinalizado | validação metodológica |
| RF22 | Comparador e rankings | Descoberta | CONFIRMADO | V1 | critério, período, classe, universo e cobertura à vista | páginas públicas; fonte licenciada |
| RF23 | Rastreador/screener | Descoberta | CONFIRMADO | V1 | filtros/ordenação/paginação e campos ausentes explícitos; salvos privados | ranking/fundamentos |
| RF24 | Calculadoras e valuation | Pesquisa | PROPOSTO | V1/V2 | premissas, fórmula, limites e resultado repetíveis; não é sinal de ordem | dados e revisão legal/metodológica |
| RF25 | Watchlist, notas, radar e alertas | Acompanhamento | PROPOSTO | MVP/V1 | configuração privada; notificações com opt-in/deduplicação | instrumento e canal |
| RF26 | Metas opcionais | Planejamento | PROPOSTO | MVP | não obrigatória; valor, moeda, data e progresso privado | carteira/histórico |
| RF27 | Simulador de alocação | Planejamento | PROPOSTO | V1 | configuração do usuário, simulação sem executar ordem | posições e preços |
| RF28 | Exportação CSV | Dados | PROPOSTO | V1 | ownership, fontes/data; proteção contra fórmula CSV | privacidade e escopo export |
| RF29 | Relatórios fiscais | Tributação | PENDENTE | V2 | regras versionadas e revisão fiscal; limites comunicados | legislação e consultoria especializada |
| RF30 | Web responsiva; app/PWA eventual | UX | PROPOSTO | MVP/V2 | fluxos responsivos acessíveis; app só com necessidade demonstrada | protótipo |
| RF31 | Administração de catálogo e ingestão | Administração | PROPOSTO | V1 | privilégio mínimo; suporte excepcional auditado | RBAC/operacional |
| RF32 | Planos pagos e assinatura | Comercial | PENDENTE | V2 | entitlement separado de propriedade/exportação de dados | decisão comercial e custos |

## Navegação e organização observadas
**CONFIRMADO:** o menu público separa classes (ações, FIIs, stocks, ETFs, BDRs, cripto, renda fixa, Tesouro), proventos, rankings, rastreador, comparador, carteira e conteúdo. Ranking, comparador e detalhe são ferramentas diferentes.
**INFERIDO:** InvestGestor deve separar tarefas “acompanhar o que já possuo” de “explorar e comparar ativos”.
**PROPOSTO:** entrada primária privada após login (“Minha carteira”) e seção pública/pesquisa (“Explorar ativos”), com contexto do usuário nunca exposto ao público.

## Classes de ativos
| Classe | Benchmark publicamente observado | Escopo recomendado no InvestGestor | Estado |
|---|---|---|---|
| Ações BR | carteira, página de ativo, indicadores e rankings | MVP para ledger; pesquisa V1 após CVM/preços | CONFIRMADO função / PROPOSTO escopo |
| FIIs/Fiagros | menu, carteira, métricas/rankings específicos | carteira MVP se regras de cotas/eventos delimitadas; análise V1 | CONFIRMADO / PENDENTE detalhamento |
| ETFs/BDRs | carteira, catálogo e comparador | MVP ledger somente se catálogo/cotação viáveis | CONFIRMADO / PENDENTE |
| Renda fixa/Tesouro | menu, carteira e comparação/rendimentos | MVP manual, com saldo informado versus projeção | CONFIRMADO / PROPOSTO |
| Stocks/REITs/ETFs globais | páginas e ferramentas internacionais | V2 após moeda, FX, corp actions e dados | CONFIRMADO / PENDENTE |
| Criptoativos | menu e ranking | V2, provedor e custódia nunca assumida | CONFIRMADO / PENDENTE |
| Dinheiro, fundos e alternativos | menu aponta fundos/startups/ativos diversos | não incluir sem requisito e fonte definidos | CONFIRMADO presença pública / PENDENTE produto |

## Indicadores por classe e setor — escopo inicial proposto
A página VALE3 mostra valuation (P/L, P/VP, P/Receita, EV/EBITDA), eficiência/margens, endividamento e crescimento e inclui médias/setores. Isso confirma existência na página pública, não metodologia correta nem transferibilidade. Para ações, avaliar inicialmente preço/resultado, valor patrimonial, rentabilidade/margem, endividamento, receita/lucro e crescimento; entidades financeiras, seguradoras e holdings precisam denominadores próprios. Para FIIs, investigar dividend yield, P/VP, vacância, inadimplência, contratos, concentração, alavancagem e prazo; métricas exigem data e fonte. ETFs/BDRs/stocks/REITs pedem composição, mercado/moeda e método adequado. Renda fixa pede indexador, taxa, vencimento, liquidez, crédito/emissor e saldo/data; não “P/L”. Cripto pede preço/volume e fonte, sem métricas corporativas. **PENDENTE:** dicionário, fórmulas, licenças, setorização, qualidade, janela e tratamento de valores negativos.

## Free/premium e limites
A página pública diz que o gerenciador é gratuito e integração B3/análise inteligente são benefícios PRO; o suporte também diz B3 exclusiva PRO. **CONFIRMADO apenas nesses itens.** Matriz completa de acesso e preços do benchmark não foi revisada em conta autenticada. Para InvestGestor, gratuito/premium continua **PENDENTE** e não deve impedir exportação nem apropriação dos dados pelo usuário.

## Requisitos não funcionais
| ID | Requisito | Classe | Estado | Prioridade | Critério de aceite | Dependências |
|---|---|---|---|---|---|---|
| RNF01 | Autenticação, sessão, CSRF, TLS, proteção contra brute force e MFA admin | Segurança | PROPOSTO | P0 beta | configurações seguras verificadas; MFA admin antes de beta público | decisão de autenticação/hosting; revisão de segurança |
| RNF02 | Ownership, deny-by-default, DTOs e proteção IDOR/XSS/SQLi/uploads | Segurança | PROPOSTO | P0 | testes entre dois usuários incluem IDs filhos/import/export; logs não expõem patrimônio ou credenciais | RF03; IG-012 |
| RNF03 | LGPD: finalidade, base legal, minimização, retenção, direitos e incidente | Privacidade | PENDENTE | P0 beta | mapa de dados e política aprovados por jurídico antes da abertura pública | decisão de cadastro; assessoria jurídica |
| RNF04 | Desempenho beta p95 proposto <1s e 50 sessões | Performance | PROPOSTO | P1 beta | benchmark com carga/dados/ambiente definidos; sem prometer SLA antes de medir | hosting; telemetria |
| RNF05 | Backup diário cifrado, restore, RPO 24h/RTO 4h propostos | Continuidade | PROPOSTO | P1 beta | restauração isolada ensaiada e procedimento documentado | hosting/orçamento |
| RNF06 | Acessibilidade alvo WCAG 2.2 AA, responsividade e pt-BR | UX/acessibilidade | PROPOSTO | P1 | fluxos por teclado e rótulos/erros legíveis; sinal não depende só de cor | protótipo/conteúdo |
| RNF07 | CI, testes, PostgreSQL, lint, scans, versões revisadas e fixtures sintéticas | Qualidade | PROPOSTO | P1 | pipeline reproduzível; falhas não mascaradas; nenhum segredo/dado real | stack e CI aprovados |
| RNF08 | Revisão regulatória antes de análise personalizada/recomendação comercial | Regulatório | PENDENTE | P0 beta | escopo/linguagem revistos por especialista; nenhum sinal/carteira recomendada antes do parecer | decisão de produto; assessoria jurídica |

Os estados dos RNFs indicam proposta do InvestGestor ou decisão pendente. A aprovação de Reviewer não substitui revisão jurídica nem testes de segurança futuros.
