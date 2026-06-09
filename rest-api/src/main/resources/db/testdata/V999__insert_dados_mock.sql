-- ============================================================================
-- 1. MOCK DE GADGETS
-- ============================================================================

-- Gadget 1: Operação Padrão (Online e Seguro)
INSERT INTO bs_gadgets (
   codigo_serie,
   nome,
   modo_operacao,
   status_conexao,
   bateria,
   latitude,
   longitude
) VALUES ( 'SN-ALPHA-001',
           'Rover de Superfície A1',
           'EXPLORACAO',
           'ONLINE',
           92.5,
           - 23.550520,
           - 46.633308 );

-- Gadget 2: Explorando área profunda sem sinal (Modo Caixa-Preta)
INSERT INTO bs_gadgets (
   codigo_serie,
   nome,
   modo_operacao,
   status_conexao,
   bateria,
   latitude,
   longitude
) VALUES ( 'SN-BETA-002',
           'Drone Subterrâneo B2',
           'CAIXA_PRETA',
           'OFFLINE',
           45.0,
           - 24.550520,
           - 47.633308 );

-- Gadget 3: Equipamento fixo detectando anomalia (Modo Alerta)
INSERT INTO bs_gadgets (
   codigo_serie,
   nome,
   modo_operacao,
   status_conexao,
   bateria,
   latitude,
   longitude
) VALUES ( 'SN-GAMMA-003',
           'Sensor Fixo - Eixo Central da Mina',
           'ALERTA',
           'ONLINE',
           12.5,
           - 19.920800,
           - 43.937800 );


-- ============================================================================
-- 2. MOCK DE TELEMETRIA
-- ============================================================================

-- Leituras do Gadget 1 (Ambiente seguro)
INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 1,
           24.5,
           45.0,
           850.0,
           5.2,
           0.1,
           0,
           current_timestamp - INTERVAL '2' HOUR );

INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 1,
           25.1,
           46.5,
           845.0,
           5.0,
           0.2,
           0,
           current_timestamp - INTERVAL '1' HOUR );

-- Leituras do Gadget 2 (Caixa-Preta: Temperatura caindo e umidade alta em caverna)
INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 2,
           14.0,
           88.5,
           0.0,
           12.5,
           0.5,
           1,
           current_timestamp - INTERVAL '5' HOUR );

INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 2,
           12.5,
           95.0,
           0.0,
           15.0,
           0.8,
           1,
           current_timestamp - INTERVAL '4' HOUR );

-- Leituras do Gadget 3 (Cenário de Crise: Aumento súbito de temperatura, gases e tremores)
INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 3,
           35.0,
           25.0,
           150.0,
           45.5,
           3.5,
           0,
           current_timestamp - INTERVAL '30' MINUTE );

INSERT INTO bs_telemetria (
   gadget_id,
   temperatura,
   umidade,
   luminosidade,
   gases_qualidade_ar,
   vibracao_impacto,
   origem_caixa_preta,
   data_leitura
) VALUES ( 3,
           42.5,
           15.0,
           50.0,
           89.9,
           7.8,
           0,
           current_timestamp - INTERVAL '5' MINUTE );


-- ============================================================================
-- 3. MOCK DE ALERTAS (Gerados a partir da análise da Telemetria)
-- ============================================================================

-- Alerta para o Gadget 2 (Atenção com as condições do terreno)
INSERT INTO bs_alertas (
   gadget_id,
   nivel_risco,
   mensagem_ia,
   acao_sugerida,
   data_alerta
) VALUES ( 2,
           'ATENCAO',
           'Alta umidade e visibilidade nula detectadas.',
           'Ativar faróis infravermelhos e reduzir velocidade de deslocamento.',
           current_timestamp - INTERVAL '4' HOUR );

-- Alertas para o Gadget 3 (Risco Iminente e Crítico)
INSERT INTO bs_alertas (
   gadget_id,
   nivel_risco,
   mensagem_ia,
   acao_sugerida,
   data_alerta
) VALUES ( 3,
           'ATENCAO',
           'Aumento atípico de gases tóxicos e temperatura no setor.',
           'Monitorar área e preparar equipe de contenção.',
           current_timestamp - INTERVAL '30' MINUTE );

INSERT INTO bs_alertas (
   gadget_id,
   nivel_risco,
   mensagem_ia,
   acao_sugerida,
   data_alerta
) VALUES ( 3,
           'CRITICO',
           'Nível letal de gases e alta vibração estrutural. Risco iminente de desabamento ou explosão.',
           'EVACUAÇÃO IMEDIATA. Bloquear acesso ao setor B.',
           current_timestamp - INTERVAL '5' MINUTE );