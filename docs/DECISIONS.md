# Decisões de produto e arquitetura
Registro IG-DISCOVERY-01. “Proposto” indica orientação a aprovar; não indica implementação.

| ID | Estado | Decisão | Consequência | Evidência |
|---|---|---|---|---|
| ADR-001 | PROPOSTO | Plataforma geral multiusuário; carteira, estratégia, metas, watchlists e parâmetros são por usuário. | Nada pessoal do fundador é padrão global; toda entidade privada verifica ownership. | AGENTS.md; RF03/RF26 |
| ADR-002 | PROPOSTO | Monólito MVC em camadas; sem microsserviços, CQRS ou event sourcing sem necessidade demonstrada. | Controller → Service → Repository → Model/DTO; integração externa isolada apenas onde necessário. | AGENTS.md; skill mvc-delivery; especificação §5 |
| ADR-003 | PROPOSTO | Livro auditável é fonte primária; posição e snapshots são projeções reconstruíveis. | Correções por retificação/estorno, replay determinístico, sem exclusão silenciosa. | financial-quality; especificação §6–7 |
| ADR-004 | PROPOSTO | Aportes, retiradas, transferências, vendas, eventos e proventos são fluxos distintos. | Transferência não infla aporte; venda não é retirada; provento contabilizado uma vez. | RF05–08, RF12–14; §7 |
| ADR-005 | PROPOSTO | Preço/dado ausente ou antigo é estado explícito, nunca zero ou inventado. | Cobertura e data-base visíveis; valor indisponível onde necessário. | AGENTS.md; §7–8 |
| ADR-006 | PROPOSTO | Valores usam BigDecimal/NUMERIC; escala, moeda, unidade e arredondamento explícitos. | Precisão interna distinta da exibição e sem float/double no ledger. | financial-quality; §6–7 |
| ADR-007 | PROPOSTO | Corte MVP recomendado: conta, carteira privada, catálogo brasileiro mínimo, compra/venda, posição, provento manual e auditoria. | Adiar integração, cotações pagas, ranking, fiscal, cripto, exterior, recomendação e assinatura. | RF01–10, RF12, RF17, RF25–26; recomendação Discovery |
| ADR-008 | PENDENTE | Thymeleaf versus SPA. Thymeleaf é hipótese de simplicidade, não requisito. | Decidir após protótipo, acessibilidade e avaliação de complexidade. | Especificação §5/§11 |
| ADR-009 | PENDENTE | Cadastro aberto versus beta por convite. | Definir política de abuso, suporte, verificação de email e operação. | RF01, RNF01–03 |
| ADR-010 | PENDENTE | Escopo do caixa e nível de preço médio: carteira, conta/corretora ou consolidado. | Amostras anonimizadas e casos de transferência devem preceder implementação do ledger. | RF05–08; §7 |
| ADR-011 | PENDENTE | Fornecedor de dados de mercado e direito de exibição/redistribuição. | brapi só para PoC até analisar termos/custo; entrada manual continua disponível. | [preços brapi](https://brapi.dev/pricing); [termos](https://brapi.dev/legal/terms-of-use) |
| ADR-012 | PENDENTE | B3 API somente após contrato, homologação, consentimento e custo confirmados. | Sem senha B3; informar status e atraso D-1; fora do MVP. | [Catálogo B3](https://developers.b3.com.br/apis/api-area-do-investidor) |
| ADR-013 | PENDENTE | Métricas versionadas por instrumento/classe/setor, janela e regra de indisponibilidade. | Não aplicar P/L/DY ou métrica corporativa a classes inadequadas. | [VALE3](https://investidor10.com.br/acoes/vale3/); rankings |
| ADR-014 | PENDENTE | Limites de análise profissional, recomendação e monetização. | Revisão jurídica antes de recomendação personalizada ou venda de análise. | [CVM analistas](https://www.gov.br/cvm/pt-br/assuntos/regulados/consultas-por-participante/analistas-de-valores-mobiliarios); RNF08 |
| ADR-015 | PENDENTE | Planos gratuitos/premium próprios e modelo de negócio. | Não copiar planos do concorrente; avaliar custo operacional, licença e valor. | Gerenciador público; matriz premium incompleta |
| ADR-016 | PROPOSTO | Fundamentos inicialmente via DFP/ITR CVM, preservando fonte, unidade, período e reapresentações. | Ingestão só após validação do esquema e obrigações ODbL. | [CVM DFP](https://dados.cvm.gov.br/dataset/cia_aberta-doc-dfp); [CVM ITR](https://dados.cvm.gov.br/dataset/cia_aberta-doc-itr) |
| ADR-017 | PROPOSTO | Navegação com entradas “Minha carteira” e “Explorar ativos”, ligando busca, comparação e detalhe. | Jornada original que separa gestão privada e descoberta pública. | Menu, rankings, comparador e ativo públicos; inferência própria |
