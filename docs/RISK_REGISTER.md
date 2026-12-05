# Registro de riscos — InvestGestor
Probabilidade/impacto qualitativos para priorizar Discovery; não substituem análise formal. Mitigações são propostas.

| ID | Risco | Prob. / impacto | Requisitos | Mitigação / critério de saída | Estado |
|---|---|---|---|---|---|
| R-01 | Acesso cruzado entre usuários por IDOR, export, import ou objeto filho | Média / Crítico | RF02–03, RF28, RNF02 | Ownership server-side em toda consulta; deny-by-default; testes A/B para leitura/escrita/importação/exportação; sem owner_id confiado do cliente. Gate antes de beta. | PROPOSTO |
| R-02 | Saldo, PM ou performance incorretos por fluxo mal classificado, arredondamento, retroatividade ou concorrência | Alta / Crítico | RF05–11, RF13, RF17 | Livro auditável, BigDecimal/NUMERIC, replay determinístico, locks/versionamento, exemplos independentes, reconciliação e cobertura incompleta explícita. | PROPOSTO |
| R-03 | Duplicação ou perda ao reimportar extrato/conciliar B3 | Alta / Alto | RF15–16 | Preview, chave de origem, idempotência, permitir operações legítimas iguais, fila de divergências e confirmação humana. Testar layouts reais anonimizados. | PENDENTE |
| R-04 | Market data sem direito de exibição/redistribuição ou licença inadequada | Média / Crítico | RF09, RF11, RF19–24 | Gate contratual antes de produção; separar fontes abertas CVM de cotações; revisar termos e exibição/exportação; não fazer scraping do benchmark. | PENDENTE |
| R-05 | Dependência de fornecedor com atraso, limite, indisponibilidade, mudança de formato ou custo | Alta / Alto | RF09–11, RF13, RF16, RF19 | Cache compartilhado, estado de stale, timeout/backoff limitado, medir cobertura e custo, fonte alternativa apenas se licenciada; ledger não bloqueado. | PENDENTE |
| R-06 | Feed D-1 ou histórico incompleto apresentado como atual/exato | Média / Alto | RF10–11, RF13, RF16 | Carimbo de data, atraso/cobertura visíveis; TWR “exato” só com valuation apropriado; reconciliar e destacar períodos incompletos. | PROPOSTO |
| R-07 | Métricas inadequadas a setor ou classe; valores negativos/missing interpretados como zero | Alta / Alto | RF19–24 | Catálogo versionado de fórmula, unidade, janela e aplicabilidade; comparar universos compatíveis; revisão por classe/setor. | PENDENTE |
| R-08 | Projeção de provento ou saldo de renda fixa confundida com valor recebido/garantido | Média / Alto | RF12–14, RF17 | Estados e linguagem distintos; premissas/fonte/data exibidas; usuário reconcilia; nenhuma promessa de rendimento. | PROPOSTO |
| R-09 | Responsabilidade regulatória por recomendação ou análise distribuída | Média / Crítico | RF22–24, RF29, RF32, RNF08 | Escopo inicial informacional/configurado pelo usuário; parecer jurídico antes de recomendações, sinal ou venda de research; aviso isolado não é controle suficiente. | PENDENTE |
| R-10 | Descumprimento LGPD: coleta excessiva, retenção indefinida, exclusão/export incompleta, incidente | Média / Crítico | RF02, RNF03 | Mapa de dados e finalidade, minimização, política de retenção, direitos, subprocessadores, incidentes e revisão legal; não coletar CPF sem necessidade. | PENDENTE |
| R-11 | Upload malicioso, arquivo inflado, macro, fórmula em CSV ou vazamento de documento | Média / Alto | RF15, RF28, RNF02 | Limites de tamanho/tipo/descompressão, validar conteúdo, não executar macros, armazenar privado, expirar arquivos e neutralizar fórmulas exportadas. | PROPOSTO |
| R-12 | Credencial B3/corretora capturada ou consentimento opaco | Baixa / Crítico | RF16, RNF01–03 | Nunca coletar senha; OAuth/consentimento oficial, escopo mínimo, revogação e armazenamento de token protegido conforme contrato. | PENDENTE |
| R-13 | Dependência comercial e escopo de planos aumentarem antes da proposta de valor provar-se | Média / Alto | RF30–32 | Adiar subscription e app nativo; decidir com usuários/custos, manter exportação e propriedade dos dados independentes de plano. | PENDENTE |
| R-14 | Scope creep em classes, integrações e automações prejudicar ledger e manutenção | Alta / Alto | RF04–32 | Entrega vertical pequena, gate por classe/fonte, adicionar abstração apenas por necessidade comprovada, monólito MVC. | PROPOSTO |
| R-15 | Falha de backup/recuperação ou perda de histórico auditável | Baixa / Crítico | RF06, RNF05 | Backups cifrados, restore testado, RPO/RTO como metas até medição, trilha fora de cascatas de exclusão, procedimento de incidente. | PROPOSTO |
| R-16 | Falha de autenticação, sessão, XSS/SQLi, brute force, segredo em repo/log | Média / Crítico | RF01, RNF01–02, RNF07 | Hash adaptativo, CSRF, cookies seguros, limitação, DTO, validação, secret scan, logs sem dados patrimoniais/tokens; MFA admin antes de público. | PROPOSTO |
| R-17 | DFP/ITR reapresentado, unidade ou consolidação mudar sem rastreabilidade | Média / Alto | RF20–21 | Preservar versões, unidade, data de publicação, identificador do emissor, consolidado/individual e reconciliação em golden dataset. | PENDENTE |
| R-18 | UX pública de ranking parecer recomendação ou induzir decisão por um único indicador | Média / Alto | RF22–24 | Critério/universo/data/metodologia visíveis; comparabilidade e limites explícitos; sem afirmar “melhor investimento”. | PROPOSTO |
| R-19 | Custos de API/infra excederem orçamento devido a polling ou ausência de cache | Média / Alto | RF09, RF16, RF18–19 | Cache por instrumento/período, cotar planos, prever limites/uso, observar consumo antes do beta; dados não são buscados por usuário individualmente. | PENDENTE |
| R-20 | Acessibilidade e precisão localizada falharem em formulários financeiros | Média / Médio | RF05, RF17, RF30, RNF06 | Teclado, rótulos, mensagens, decimal/moeda e datas pt-BR; estados não codificados só por cor. | PROPOSTO |

## Bloqueadores para beta público
1. R-01 e R-02 com evidências de verificação independente.
2. R-04, R-09 e R-10 avaliados por contrato/revisão jurídica.
3. R-05 e R-19 com orçamento e limites operacionais reais.
4. R-15 com restauração ensaiada; R-16 com revisão de segurança.
5. R-03 fechado para qualquer importação disponibilizada.
