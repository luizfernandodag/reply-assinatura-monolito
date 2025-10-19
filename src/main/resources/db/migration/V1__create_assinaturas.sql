CREATE TABLE IF NOT EXISTS assinaturas (
  id BIGSERIAL PRIMARY KEY,
  cliente_id BIGINT NOT NULL,
  plano VARCHAR(100) NOT NULL,
  status VARCHAR(20) NOT NULL,
  data_criacao TIMESTAMP NOT NULL DEFAULT NOW()
);

-- tabela outbox para integrar/eventos (outbox pattern)
CREATE TABLE IF NOT EXISTS outbox_message (
  id BIGSERIAL PRIMARY KEY,
  aggregate_type VARCHAR(100),
  aggregate_id BIGINT,
  type VARCHAR(100),
  payload TEXT,
  created_at TIMESTAMP NOT NULL DEFAULT NOW(),
  processed BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_outbox_unprocessed ON outbox_message(processed, created_at);
