# Backlog de Discovery — InvestGestor
Prioridade: P0 antes de codificar; P1 MVP; P2 V1; P3 V2. Classificação: CONFIRMADO (comportamento público observado), INFERIDO, PROPOSTO ou PENDENTE. Confirmação é sobre evidência pública, não implementação interna do benchmark.

## Produto e navegação
| ID | Estado | Prio | Requisito e aceite | Dependências | Evidência |
|---|---|---|---|---|---|
| IG-001 | PROPOSTO | P0 | Produto geral multiusuário. Aceite: nenhuma regra supõe perfil/carteira do fundador; toda leitura/escrita privada confirma dono no servidor. | Reviewer; ADR-001 | AGENTS.md; RF03 |
| IG-002 | PROPOSTO | P0 | Aprovar corte MVP de ledger/carteira antes de pesquisa pública. Aceite: itens P2/P3 não bloqueiam fluxo básico nem exigem fornecedor externo. | IG-001; ADR-007 | Discovery |
| IG-003 | PENDENTE | P0 | Decidir convite/cadastro aberto, nome/domínio, suporte e comercialização. Aceite: ADR identifica custos, owner operacional e critérios de beta. | responsável; ADR-009/015 | especificação §11 |
| IG-004 | INFERIDO | P1 | Separar “Minha carteira” e “Explorar ativos”; mostrar estados vazios e navegação acessível. Aceite: pesquisa não altera carteira; posição é alcançável em até duas ações após login. | protótipo; IG-001 | Menu público, rankings → comparador → rastreador → ativo |

## Conta, segurança e dados privados
| ID | Estado | Prio | Requisito e aceite | Dependências | Evidência |
|---|---|---|---|---|---|
| IG-010 / RF01 | PROPOSTO | P1 | Criar conta, verificar email, login/logout e recuperação por token único expirável; usuário bloqueado não acessa recursos privados. Aceite: token expirado/reusado falha e resposta não revela se email existe. | política de acesso/email | AGENTS.md; RF01 |
| IG-011 / RF02 | PROPOSTO | P1 | Preferências de idioma/moeda/fuso, consentimentos, exportação própria e solicitação de exclusão. Aceite: export só do dono e pedido acompanha prazo/estado de retenção. | IG-010; política LGPD | LGPD; RF02/RNF03 |
| IG-012 / RF03 | PROPOSTO | P1 | Criar/renomear/arquivar carteiras privadas. Aceite: testes A/B cobrem carteira, operação filha, importação e exportação; owner nunca vem confiável do cliente. | IG-010; ADR-001 | AGENTS.md; RNF02 |
| IG-013 / RNF01–03 | PROPOSTO | P0 | Baseline de auth, autorização, minimização, retenção, direitos e incidentes. Aceite: mapa de dados/finalidade/base legal e revisão jurídica antes de beta; CPF não obrigatório no MVP. | decisão do beta; assessoria jurídica | LGPD; RNF01–03 |

## Ativos, operações e carteira
| ID | Estado | Prio | Requisito e aceite | Dependências | Evidência |
|---|---|---|---|---|---|
| IG-020 / RF04 | PROPOSTO | P1 | Catálogo global com ID estável, classe, mercado, moeda e histórico de ticker; entrada não depende dos ativos do fundador. Aceite: ticker alterado preserva identidade e histórico. | classes/catálogo | benchmark de classes; RF04 |
| IG-021 / RF05 | CONFIRMADO | P1 | Registrar compra/venda com carteira, ativo, data, quantidade, preço, moeda, custos e instituição opcional; prévia e bloqueio de excesso. Aceite: preço pago editável e operação inválida não muda ledger. | IG-012/020; ADR-010 | Suporte Investidor10 descreve compras/vendas e preço editável |
| IG-022 / RF06 | PROPOSTO | P1 | Corrigir/estornar com auditoria e recalcular estado desde data afetada. Aceite: ator, instante, motivo e antes/depois rastreáveis; ordenação na mesma data estável. | IG-021 | Harness; RF06; suporte só confirma edição |
| IG-023 / RF07 | PROPOSTO | P1 | Mostrar quantidade, custo remanescente, PM, preço de referência, valor de mercado e resultados separados. Aceite: reproduzir exemplo §7; preço ausente nunca vira zero. | IG-020–022; cotação/proveniência | RF07; contratos financeiros §7 |
| IG-024 / RF08 | PENDENTE | P0 | Definir caixa completo, aportes, saques, transferências e unidade de consolidação. Aceite: transferência interna não altera contribuição consolidada nem duplica patrimônio. | ADR-010; amostras anonimizadas | RF08; §7 |
| IG-025 | PROPOSTO | P1 | Eventos societários distintos: split, grupamento, bonificação, amortização. Aceite: custo total/quantidade conforme regra versionada; ticker alterado não duplica posição. | IG-020/022; fonte de eventos | §7; RF13 |
| IG-026 / RF17 | PROPOSTO | P1 | Renda fixa manual com emissor, indexador/taxa, aportes, vencimento/liquidez, amortizações e saldo informado com data. Aceite: projeção e saldo reportado visualmente separados. | classes e cálculo aprovados | RF17 |
| IG-027 / RF09–10 | PROPOSTO | P1 | Dashboard por carteira e consolidado, distribuição e histórico patrimonial. Aceite: fonte/data/cobertura visíveis; sem reconstruir preço histórico inexistente. | IG-021–026; snapshots/preço | RF09–10; carteira pública |
| IG-028 / RF12 | PROPOSTO | P1 | Provento manual bruto, imposto, líquido, tipo, datas e estado. Aceite: previsto/provisionado/recebido não se confundem; totais reconciliáveis. | IG-020–023 | RF12; gerenciador público |

## Dados, pesquisa e integrações
| ID | Estado | Prio | Requisito e aceite | Dependências | Evidência |
|---|---|---|---|---|---|
| IG-030 / RF13–14 | PROPOSTO | P2 | Eventos públicos, direito na data-base, agenda e totais por período. Aceite: previsão separada do pago e reconciliação preserva histórico. | fornecedor/licença; IG-028 | Carteira/radar observados |
| IG-031 / RF15 | PROPOSTO | P2 | Importar arquivo com preview, validação por linha, mapeamento, confirmação e reimport idempotente. Aceite: não duplica reimport, não descarta eventos iguais legítimos e escapa fórmulas em CSV. | amostras anonimizadas; IG-021 | RF15 |
| IG-032 / RF16 | PENDENTE | P3 | Integração B3 read-only após contrato, autorização, homologação e custo. Aceite: consentimento revogável, sincronização D-1, status/reconciliação; jamais senha B3. | licença/B2B/sandbox | B3 Developers; RF16 |
| IG-033 / RF19–21 | PROPOSTO | P2 | Detalhe do ativo e fundamentos com fonte, unidade, publicação, data e versão; indicadores por classe/setor. Aceite: períodos LTM/anual/trimestral e consolidado/individual identificados; inaplicável não vira zero. | CVM; mapeamento; metodologia | VALE3; CVM DFP/ITR |
| IG-034 / RF22–23 | PROPOSTO | P2 | Rankings, filtros e comparadores declaram classe, critério, período, universo e cobertura. Aceite: não cruza métrica incompatível sem alerta; campos ausentes explícitos e filtros salvos privados. | IG-020/033; dados/licença | Rankings/comparador públicos |
| IG-035 / RF24 | PROPOSTO | P2 | Calculadoras mostram fórmula, premissas, aplicabilidade e resultado repetível. Aceite: método inaplicável é indisponível; sem preço-alvo imposto ou instrução de negociação. | dados e revisão metodológica/legal | Graham público; RF24 |
| IG-036 / RF11 | PROPOSTO | P2 | TWR/XIRR e benchmark equivalente com método, moeda, janela e convenção declarados. Aceite: exemplos conhecidos reconciliam; insuficiência ou raízes múltiplas são sinalizadas. | IG-023/024/027; benchmark licenciado | RF11; método requer decisão |
| IG-037 / RF18 | PENDENTE | P3 | Mercados externos/cripto e FX só após validar cobertura/licença/custo. Aceite: moeda base e moeda do ativo separadas, datas FX e fracionamento explícitos. | fornecedor; regras por classe | classes benchmark; custo pendente |
| IG-038 / RF25–27 | PROPOSTO | P1/P2 | Watchlist, notas, metas e critérios são opcionais e privados; alertas consentidos; simulador não executa ordem. Aceite: uso independe de meta e notificação pode ser revogada/deduplicada. | IG-012; notificação | RF25–27; radar público |
| IG-039 / RF28–29 | PENDENTE | P2/P3 | Exportação e relatórios fiscais versionados após revisar dados, regras e especialista. Aceite: export tem fonte/data-base; fiscal identifica exercício, classe e versão normativa. | IG-011–013; jurídico/fiscal | RF28–29 |
| IG-040 / RF31–32 | PENDENTE | P2/P3 | Administração mínima e planos só se aprovados. Aceite: suporte privilegiado excepcional é auditado; pagamento não muda propriedade nem acesso aos próprios dados. | RBAC; ADR-015; custos | RF31–32 |

## Operação e qualidade
| ID | Estado | Prio | Requisito e aceite | Dependências | Evidência |
|---|---|---|---|---|---|
| IG-050 / RNF04–05 | PROPOSTO | P1 | Medir desempenho e estabelecer recuperação. Aceite: carga de referência definida, backup cifrado e restore ensaiado; endpoints operacionais restritos. | hospedagem/orçamento | RNF04–05 |
| IG-051 / RNF06 | PROPOSTO | P1 | Interface responsiva, pt-BR, teclado, feedback acessível; objetivo WCAG 2.2 AA. Aceite: fluxo crítico sem mouse, status não só por cor. | protótipo/conteúdo | RNF06 |
| IG-052 / RNF07 | PROPOSTO | P1 | CI com build, testes, PostgreSQL, lint e varreduras; fixtures sintéticas. Aceite: falhas não mascaradas e segredos/dados reais ausentes de repo/logs. | stack e CI aprovados | RNF07|


| IG-053 / RF30 | PROPOSTO | P1 | Web responsiva no MVP; app nativo/PWA só após necessidade comprovada. Aceite: carteira, operação e provento funcionam em larguras móveis e desktop, com navegação acessível. | protótipo; IG-051 | RF30; classes de tela públicas observadas |
| IG-054 / RNF08 | PENDENTE | P0 beta | Definir fronteira entre ferramenta informacional e recomendação/análise profissional. Aceite: revisão jurídica documentada antes de monetizar análise, publicar carteira recomendada ou sinal; conteúdo inicial não manda comprar/vender. | ADR-014; escopo comercial | CVM analistas; RNF08 |
