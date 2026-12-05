# InvestGestor — contrato de trabalho do Codex
Leia `docs/ESPECIFICACAO.md` antes de qualquer tarefa. Produto multiusuário, independente da estratégia do fundador; MVC em camadas, sem overengineering. Os requisitos propostos ainda precisam de aceite. Use a skill pertinente em `.agents/skills/` (se sua versão não fizer descoberta automática, leia o SKILL.md diretamente).

## Harness
1. Receba uma tarefa com ID e escopo; inspecione repositório, branch, status, versões e instruções existentes. Não sobrescreva trabalho de terceiros.
2. Em discovery, só documentação. Liste evidência, lacunas, hipóteses, decisões e riscos; proponha uma fatia vertical pequena. Não invente testes ou dados.
3. Antes de codificar, confirme critérios de aceite e arquivos previstos. Implemente somente escopo autorizado, sem trocar stack ou adicionar dependências sem justificativa.
4. Execute testes focados, suíte completa e `./mvnw verify` (Windows: `mvnw.cmd verify`) quando projeto existir; registre contagens, falhas e gates não executados. PostgreSQL real via Testcontainers para migrações/integridade; sem substituir silenciosamente por H2.
5. Reporte evidências e diff, decisões, riscos, status de branch e working tree. Aguarde autorização para commit, push, PR, merge ou deploy.

## Invariantes
- Toda entidade privada pertence a um usuário ou a uma carteira autorizada; teste usuário A vs B em todos os fluxos. Nunca confiar em owner_id enviado pelo cliente.
- Ledger financeiro auditável, BigDecimal, transações, reconciliação e recálculo retroativo; não duplicar eventos. Preços e posições ausentes não são zero.
- Sem segredo, dados reais de usuários ou senha de corretora/B3 em repositório, logs ou fixtures. Provedores externos com autorização e licença adequada; não copiar código, layouts ou bancos do concorrente.
- Dados fundamentais e cálculos com proveniência, metodologia e data. Nenhuma política financeira pessoal vira requisito global.
- Sem microsserviços, arquitetura hexagonal obrigatória ou abstração prematura. Controller → Service → Repository. Preferir código simples e testes de comportamento.

## Primeira tarefa
`IG-DISCOVERY-01`: revisar a especificação, validar cobertura e conflitos, classificar evidências públicas, propor ADRs e backlog com dependências/aceite. Não criar aplicação ainda. Se não puder navegar, indicar lacuna, usar URLs disponíveis e não alegar verificação. Entregar `docs/DISCOVERY_REVIEW.md`, `docs/BACKLOG.md` e `docs/DECISIONS.md` para revisão.
