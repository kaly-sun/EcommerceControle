----- Marca ------

INSERT INTO marca (id, nome, paisorigem, anofundacao, logo, siteoficial)
VALUES (1, 'Sony Interactive Entertainment', 'Japão', 1946,
        'data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIHZpZXdCb3g9JzAgMCAyMDAgODAnPjxyZWN0IHdpZHRoPScyMDAnIGhlaWdodD0nODAnIGZpbGw9J3doaXRlJy8+PHRleHQgeD0nMTAwJyB5PSc1NCcgZm9udC1mYW1pbHk9J0FyaWFsIEJsYWNrLEFyaWFsJyBmb250LXNpemU9JzQ0JyBmb250LXdlaWdodD0nOTAwJyBmaWxsPScjMDAzMDg3JyB0ZXh0LWFuY2hvcj0nbWlkZGxlJyBsZXR0ZXItc3BhY2luZz0nLTEnPlNPTlk8L3RleHQ+PC9zdmc+',
        'https://www.playstation.com');

INSERT INTO marca (id, nome, paisorigem, anofundacao, logo, siteoficial)
VALUES (2, 'Microsoft Xbox', 'Estados Unidos', 1975,
        'data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIHZpZXdCb3g9JzAgMCAyMTAgMTAwJz48cmVjdCB4PScwJyB5PScwJyB3aWR0aD0nNDYnIGhlaWdodD0nNDYnIGZpbGw9JyNmMjUwMjInLz48cmVjdCB4PSc1MicgeT0nMCcgd2lkdGg9JzQ2JyBoZWlnaHQ9JzQ2JyBmaWxsPScjN2ZiYTAwJy8+PHJlY3QgeD0nMCcgeT0nNTInIHdpZHRoPSc0NicgaGVpZ2h0PSc0NicgZmlsbD0nIzAwYTRlZicvPjxyZWN0IHg9JzUyJyB5PSc1Micgd2lkdGg9JzQ2JyBoZWlnaHQ9JzQ2JyBmaWxsPScjZmZiOTAwJy8+PHRleHQgeD0nMTEwJyB5PSczOCcgZm9udC1mYW1pbHk9J1NlZ29lIFVJLEFyaWFsJyBmb250LXNpemU9JzIwJyBmb250LXdlaWdodD0nNjAwJyBmaWxsPScjNzM3MzczJyBkb21pbmFudC1iYXNlbGluZT0nbWlkZGxlJz5NaWNyb3NvZnQ8L3RleHQ+PHRleHQgeD0nMTEwJyB5PSc2OCcgZm9udC1mYW1pbHk9J1NlZ29lIFVJLEFyaWFsJyBmb250LXNpemU9JzE1JyBmaWxsPScjNzM3MzczJyBkb21pbmFudC1iYXNlbGluZT0nbWlkZGxlJz5YYm94PC90ZXh0Pjwvc3ZnPg==',
        'https://www.xbox.com');

INSERT INTO marca (id, nome, paisorigem, anofundacao, logo, siteoficial)
VALUES (3, 'Nintendo', 'Japão', 1889,
        'data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIHZpZXdCb3g9JzAgMCAyMDAgODAnPjxyZWN0IHdpZHRoPScyMDAnIGhlaWdodD0nODAnIHJ4PScxMicgZmlsbD0nI2U0MDAwZicvPjx0ZXh0IHg9JzEwMCcgeT0nNTInIGZvbnQtZmFtaWx5PSdBcmlhbCxzYW5zLXNlcmlmJyBmb250LXNpemU9JzMwJyBmb250LXdlaWdodD0nYm9sZCcgZmlsbD0nd2hpdGUnIHRleHQtYW5jaG9yPSdtaWRkbGUnPk5pbnRlbmRvPC90ZXh0Pjwvc3ZnPg==',
        'https://www.nintendo.com');

INSERT INTO marca (id, nome, paisorigem, anofundacao, logo, siteoficial)
VALUES (4, '8BitDo', 'China', 2013,
        'data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIHZpZXdCb3g9JzAgMCAyMDAgODAnPjxyZWN0IHdpZHRoPScyMDAnIGhlaWdodD0nODAnIHJ4PScxMCcgZmlsbD0nIzFhMWEyZScvPjx0ZXh0IHg9JzEwMCcgeT0nNTEnIGZvbnQtZmFtaWx5PSdBcmlhbCBCbGFjayxBcmlhbCcgZm9udC1zaXplPScyOCcgZm9udC13ZWlnaHQ9JzkwMCcgZmlsbD0nIzRmYzNmNycgdGV4dC1hbmNob3I9J21pZGRsZSc+OEJpdERvPC90ZXh0Pjwvc3ZnPg==',
        'https://www.8bitdo.com');


----- Plataformas ------

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (1, 'PlayStation 5', 'Sony', '9ª Geração', 'Console', 2020);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (2, 'PlayStation 4', 'Sony', '8ª Geração', 'Console', 2013);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (3, 'Xbox Series X|S', 'Microsoft', '9ª Geração', 'Console', 2020);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (4, 'Xbox One', 'Microsoft', '8ª Geração', 'Console', 2013);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (5, 'Nintendo Switch', 'Nintendo', '8ª Geração', 'Console Híbrido', 2017);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (6, 'Nintendo Switch OLED', 'Nintendo', '8ª Geração', 'Console Híbrido', 2021);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (7, 'Nintendo Switch Lite', 'Nintendo', '8ª Geração', 'Console Portátil', 2019);

INSERT INTO plataforma (id, nome, fabricante, geracao, tipo, anolancamento)
VALUES (8, 'PC / Windows', 'Multiplataforma', '-', 'Computador', 2000);


------ Modelos ------
-- IDs auto-gerados em ordem de inserção: 1=DualSense, 2=DualShock4, 3=XboxWireless,
-- 4=XboxOne, 5=SwitchPro, 6=JoyConL, 7=JoyConR, 8=DualSenseEdge,
-- 9=XboxElite2, 10=SN30Pro+, 11=8BitDoPro2, 12=8BitDoUltimate

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2020, true, 1, 1, 'CFI-ZCT1W', 'Controle oficial do PS5 com feedback háptico e gatilhos adaptáveis', 'DualSense', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2013, true, 1, 2, 'CUH-ZCT2', 'Controle oficial do PS4 com touchpad e barra de luz', 'DualShock 4', 'v2');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2020, true, 2, 3, '1914', 'Controle oficial Xbox Series X|S com textura aprimorada e USB-C', 'Xbox Wireless Controller', 'v3');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2013, true, 2, 4, '1537', 'Controle oficial Xbox One com vibração de precisão', 'Xbox One Controller', 'v2');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2017, true, 3, 5, 'HAC-013', 'Controle Pro oficial do Nintendo Switch com NFC e giroscópio', 'Switch Pro Controller', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2017, true, 3, 5, 'HAC-015', 'Joy-Con esquerdo do Nintendo Switch com controle de movimento', 'Joy-Con (L)', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2017, true, 3, 5, 'HAC-016', 'Joy-Con direito do Nintendo Switch com NFC e câmera IR', 'Joy-Con (R)', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2023, true, 1, 1, 'CFI-ZCT1W-E', 'Controle pro do PS5 com botões traseiros e dead zones ajustáveis', 'DualSense Edge', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2019, true, 2, 3, 'FST-00001', 'Controle pro premium Xbox com 40h de bateria e paddles intercambiáveis', 'Xbox Elite Wireless Series 2', 'v2');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2019, true, 4, 8, '83GA', 'Controle estilo SNES compatível com PC, Android e Nintendo Switch', '8BitDo SN30 Pro+', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2021, true, 4, 8, '80EA', 'Controle ergonômico com giroscópio e suporte a múltiplas plataformas', '8BitDo Pro 2', 'v1');

INSERT INTO modelo (anolancamento, ativo, id_marca, id_plataforma, codigoreferencia, descricao, nome, versao)
VALUES (2022, true, 4, 8, '82GA', 'Controle premium com hall effect joysticks e dock de carregamento incluso', '8BitDo Ultimate', 'v1');


----- Cores ------

INSERT INTO cor (id, nome, descricao) VALUES (1,  'Midnight Black',      'Preto profundo disponível em controles PlayStation e Xbox');
INSERT INTO cor (id, nome, descricao) VALUES (2,  'Cosmic Red',          'Vermelho vibrante da linha DualSense PS5');
INSERT INTO cor (id, nome, descricao) VALUES (3,  'Galactic Purple',     'Roxo metálico premium da linha DualSense PS5');
INSERT INTO cor (id, nome, descricao) VALUES (4,  'Stellar Blue',        'Azul profundo da linha DualSense PS5');
INSERT INTO cor (id, nome, descricao) VALUES (5,  'Volt',                'Verde neon exclusivo da linha Xbox Series');
INSERT INTO cor (id, nome, descricao) VALUES (6,  'Shock Blue',          'Azul vibrante da linha Xbox Series');
INSERT INTO cor (id, nome, descricao) VALUES (7,  'Carbon Black',        'Preto texturizado padrão da linha Xbox Series');
INSERT INTO cor (id, nome, descricao) VALUES (8,  'Neon Red',            'Vermelho neon Joy-Con Nintendo Switch');
INSERT INTO cor (id, nome, descricao) VALUES (9,  'Neon Blue',           'Azul neon Joy-Con Nintendo Switch');
INSERT INTO cor (id, nome, descricao) VALUES (10, 'Smash Black Edition', 'Preto edição temática Super Smash Bros');
INSERT INTO cor (id, nome, descricao) VALUES (11, 'Robot White',         'Branco clássico da linha Xbox');
INSERT INTO cor (id, nome, descricao) VALUES (12, 'Pulse Red',           'Vermelho intenso exclusivo da linha Xbox');
INSERT INTO cor (id, nome, descricao) VALUES (13, 'Nova Pink',           'Rosa vibrante da linha DualSense PS5');
INSERT INTO cor (id, nome, descricao) VALUES (14, 'Starlight Blue',      'Azul estrelado da linha DualSense PS5');
INSERT INTO cor (id, nome, descricao) VALUES (15, 'Classic Grey',        'Cinza clássico 8BitDo');
INSERT INTO cor (id, nome, descricao) VALUES (16, 'Transparent Blue',    'Azul transparente estilo retro 8BitDo');
INSERT INTO cor (id, nome, descricao) VALUES (17, 'Glacier White',       'Branco gelo da linha DualShock 4');
INSERT INTO cor (id, nome, descricao) VALUES (18, 'Neon Yellow',         'Amarelo neon Joy-Con Nintendo Switch');
INSERT INTO cor (id, nome, descricao) VALUES (19, 'Deep Earth',          'Marrom terra da edição especial Xbox');
INSERT INTO cor (id, nome, descricao) VALUES (20, 'Aqua Shift',          'Azul aqua com efeito especial Xbox');


----- Especificação técnica ------
-- IDs 1-7: originais (mantidos); IDs 8-19: um por cada novo controle

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (1, 12, 0.280, 'Bluetooth 5.1 / USB-C', '160x66x106 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (2, 8, 0.210, 'Bluetooth 2.1 / USB', '161x57x100 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Touchpad, Barra de Luz');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (3, 40, 0.287, 'Bluetooth / USB-C / Xbox Wireless', '153x60x100 mm', 'Plástico ABS',
        'Impulso Triggers, Vibração Avançada');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (4, 30, 0.260, 'Bluetooth / USB', '150x62x98 mm', 'Plástico ABS',
        'Vibração');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (5, 40, 0.246, 'Bluetooth / USB-C', '157x106x60 mm', 'Plástico ABS',
        'NFC, Giroscópio, HD Rumble');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (6, 20, 0.052, 'Bluetooth', '102x35x28 mm', 'Plástico ABS',
        'HD Rumble, Acelerômetro, Giroscópio');

INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (7, 20, 0.052, 'Bluetooth', '102x35x28 mm', 'Plástico ABS',
        'HD Rumble, Acelerômetro, Giroscópio, NFC, Câmera IR');

-- DualSense Midnight Black
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (8, 12, 0.280, 'Bluetooth 5.1 / USB-C', '160x66x106 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis');

-- DualSense Cosmic Red
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (9, 12, 0.280, 'Bluetooth 5.1 / USB-C', '160x66x106 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis');

-- DualSense Stellar Blue
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (10, 12, 0.280, 'Bluetooth 5.1 / USB-C', '160x66x106 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis');

-- DualSense Nova Pink
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (11, 12, 0.280, 'Bluetooth 5.1 / USB-C', '160x66x106 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis');

-- DualSense Edge
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (12, 6, 0.325, 'Bluetooth 5.1 / USB-C', '160x66x110 mm', 'Plástico ABS + Borracha',
        'Giroscópio, Acelerômetro, Trackpad, Feedback Háptico, Gatilhos Adaptáveis, Botões Traseiros, Dead Zone Ajustável');

-- DualShock 4 Glacier White
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (13, 8, 0.210, 'Bluetooth 2.1 / USB', '161x57x100 mm', 'Plástico ABS',
        'Giroscópio, Acelerômetro, Touchpad, Barra de Luz');

-- Xbox Wireless Robot White
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (14, 40, 0.287, 'Bluetooth / USB-C / Xbox Wireless', '153x60x100 mm', 'Plástico ABS',
        'Impulso Triggers, Vibração Avançada');

-- Xbox Wireless Shock Blue
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (15, 40, 0.287, 'Bluetooth / USB-C / Xbox Wireless', '153x60x100 mm', 'Plástico ABS',
        'Impulso Triggers, Vibração Avançada');

-- Xbox Elite Wireless Series 2
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (16, 40, 0.345, 'Bluetooth / USB-C / Xbox Wireless', '153x68x104 mm', 'Plástico ABS + Borracha + Metal',
        'Triggers com tensão ajustável, Vibração, Paddles traseiros intercambiáveis, Trava de gatilho');

-- Switch Pro Controller padrão
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (17, 40, 0.246, 'Bluetooth / USB-C', '157x106x60 mm', 'Plástico ABS',
        'NFC, Giroscópio, HD Rumble');

-- Joy-Con par Neon Red/Blue
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (18, 20, 0.099, 'Bluetooth', '102x35x28 mm (cada)', 'Plástico ABS',
        'HD Rumble, Acelerômetro, Giroscópio, NFC, Câmera IR');

-- 8BitDo Pro 2
INSERT INTO especificacaotecnica (id, autonomiabateria, peso, conectividade, dimensoes, material, sensoresextras)
VALUES (19, 20, 0.168, 'Bluetooth 5.0 / USB-C / 2.4G', '156x64x58 mm', 'Plástico ABS',
        'Giroscópio, Motion Control, Vibração, Turbo, Perfis customizáveis');


------ Categoria ------
-- IDs auto-gerados: 1=Padrão, 2=PRO, 3=Limitada, 4=Série, 5=Multiplataforma, 6=Retro

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Edição Padrão', 'Controles da linha padrão de cada fabricante', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Controle PRO', 'Controles premium com recursos avançados para jogadores competitivos', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Edição Limitada', 'Controles em edições especiais com design exclusivo', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Controle Série', 'Linha de controles da geração atual de cada console', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Multiplataforma', 'Controles compatíveis com múltiplas plataformas e sistemas', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categoria (nome, descricao, datacadastro, dataalteracao)
VALUES ('Retro / Clássico', 'Controles com design inspirado nos clássicos dos videogames', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (1, 'Xbox Wireless Controller – Carbon Black', 'Carbon Black',
        'Controle oficial Xbox Series X|S com textura aprimorada, Share button e conexão USB-C.',
        379.90, 20, '2023-05-01', 2, 3, 3, 3);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (2, 'DualSense – Galactic Purple', 'Galactic Purple',
        'Controle oficial PS5 com feedback háptico, gatilhos adaptáveis e design roxo metálico.',
        469.90, 18, '2023-02-15', 1, 1, 1, 1);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (3, 'Switch Pro Controller – Smash Edition', 'Smash Black Edition',
        'Edição especial Super Smash Bros com bateria de 40h, NFC e HD Rumble.',
        499.90, 10, '2022-11-10', 3, 5, 5, 5);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (4, 'DualSense – Midnight Black', 'Midnight Black',
        'Controle oficial PS5 em preto. Feedback háptico, gatilhos adaptáveis e carregamento USB-C.',
        469.90, 25, '2020-11-12', 1, 1, 1, 8);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (5, 'DualSense – Cosmic Red', 'Cosmic Red',
        'DualSense em vermelho vibrante com todas as funcionalidades do controle oficial do PS5.',
        469.90, 15, '2021-06-11', 1, 1, 1, 9);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (6, 'DualSense – Stellar Blue', 'Stellar Blue',
        'DualSense em azul profundo, combinando design elegante com a tecnologia de ponta do PS5.',
        469.90, 12, '2021-06-11', 1, 1, 1, 10);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (7, 'DualSense – Nova Pink', 'Nova Pink',
        'Edição especial DualSense em rosa vibrante para o PS5.',
        489.90, 8, '2023-10-05', 1, 1, 1, 11);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (8, 'DualSense Edge – Midnight Black', 'Midnight Black',
        'Controle pro do PS5 com botões traseiros intercambiáveis, dead zones e perfis customizáveis.',
        1099.90, 5, '2023-01-26', 1, 8, 1, 12);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (9, 'DualShock 4 – Glacier White', 'Glacier White',
        'Controle oficial PS4 em branco com touchpad, barra de luz e vibração dupla.',
        349.90, 20, '2021-01-01', 1, 2, 2, 13);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (10, 'Xbox Wireless Controller – Robot White', 'Robot White',
        'Controle Xbox Series X|S em branco clássico com Share button e USB-C.',
        379.90, 22, '2020-11-10', 2, 3, 3, 14);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (11, 'Xbox Wireless Controller – Shock Blue', 'Shock Blue',
        'Controle Xbox Series em azul vibrante com textura aprimorada e conexão Bluetooth.',
        379.90, 14, '2021-03-01', 2, 3, 3, 15);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (12, 'Xbox Elite Wireless Series 2 – Carbon Black', 'Carbon Black',
        'Controle pro premium da Microsoft com paddles intercambiáveis, 40h de bateria e gatilhos com ajuste de tensão.',
        1149.90, 4, '2020-11-10', 2, 9, 3, 16);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (13, 'Switch Pro Controller – Black', 'Midnight Black',
        'Controle Pro padrão do Nintendo Switch com NFC, giroscópio e HD Rumble.',
        449.90, 16, '2017-03-03', 3, 5, 5, 17);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (14, 'Joy-Con (L)+(R) – Neon Red / Neon Blue', 'Neon Red / Neon Blue',
        'Par de Joy-Con em vermelho e azul neon para Nintendo Switch. Inclui HD Rumble e controle de movimento.',
        389.90, 20, '2017-03-03', 3, 6, 5, 18);

INSERT INTO controle (id, nome, cor, descricao, preco, estoque, datalancamento, id_marca, id_modelo, id_plataforma, id_especificacao_tecnica)
VALUES (15, '8BitDo Pro 2 – Classic Grey', 'Classic Grey',
        'Controle ergonômico compatível com PC, Android e Nintendo Switch via Bluetooth, USB-C e receptor 2.4G.',
        349.90, 18, '2021-09-01', 4, 11, 8, 19);


INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (1,  1); -- Xbox Carbon Black  → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (1,  4); -- Xbox Carbon Black  → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (2,  1); -- DualSense Purple   → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (2,  3); -- DualSense Purple   → Limitada
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (3,  2); -- Switch Pro Smash   → PRO
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (3,  3); -- Switch Pro Smash   → Limitada
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (4,  1); -- DualSense Black    → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (4,  4); -- DualSense Black    → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (5,  1); -- DualSense Red      → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (5,  4); -- DualSense Red      → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (6,  1); -- DualSense Blue     → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (6,  4); -- DualSense Blue     → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (7,  1); -- DualSense Pink     → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (7,  3); -- DualSense Pink     → Limitada
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (8,  2); -- DualSense Edge     → PRO
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (9,  1); -- DualShock 4 White  → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (9,  4); -- DualShock 4 White  → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (10, 1); -- Xbox Robot White   → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (10, 4); -- Xbox Robot White   → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (11, 1); -- Xbox Shock Blue    → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (11, 4); -- Xbox Shock Blue    → Série
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (12, 2); -- Xbox Elite S2      → PRO
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (13, 1); -- Switch Pro Black   → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (14, 1); -- Joy-Con pair       → Padrão
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (15, 5); -- 8BitDo Pro 2       → Multiplataforma
INSERT INTO controle_categoria (id_controle, id_categoria) VALUES (15, 6); -- 8BitDo Pro 2       → Retro/Clássico


----- Estoque ------
-- produto_id referencia o id do controle correspondente

INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (1,  20);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (2,  18);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (3,  10);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (4,  25);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (5,  15);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (6,  12);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (7,   8);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (8,   5);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (9,  20);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (10, 22);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (11, 14);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (12,  4);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (13, 16);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (14, 20);
INSERT INTO estoque (produto_id, quantidade_disponivel) VALUES (15, 18);


SELECT setval('cor_id_seq', 20, true);
SELECT setval('marca_id_seq', 4, true);
SELECT setval('plataforma_id_seq', 8, true);
SELECT setval('especificacaotecnica_id_seq', 19, true);
SELECT setval('controle_id_seq', 15, true);


-- =========================
-- USUÁRIOS
-- =========================
-- IDs auto-gerados: admin=1, user=2
-- senha plaintext: 123456
-- hash: +RMra81+PVL2HQWuh7xAkSohHzzzq62hw4zuaEpFHXbE0+pX+fzwOpTqmmuDA19zusgadv4fnMnHqLd2S32aXQ==

INSERT INTO usuario (perfil, dataalteracao, datacadastro, email, login, nome, senha, telefone)
VALUES ('ADM', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'admin@email.com', 'admin', 'Kay',
        '+RMra81+PVL2HQWuh7xAkSohHzzzq62hw4zuaEpFHXbE0+pX+fzwOpTqmmuDA19zusgadv4fnMnHqLd2S32aXQ==', 11999999999);

INSERT INTO usuario (perfil, dataalteracao, datacadastro, email, login, nome, senha, telefone)
VALUES ('USER', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'user@email.com', 'user', 'Kay',
        '+RMra81+PVL2HQWuh7xAkSohHzzzq62hw4zuaEpFHXbE0+pX+fzwOpTqmmuDA19zusgadv4fnMnHqLd2S32aXQ==', 11999899999);


-- =========================
-- ENDEREÇO DE ENTREGA
-- =========================
-- usuario_id=2 (USER), ID auto-gerado = 1

INSERT INTO endereco_entrega (usuario_id, cep, logradouro, numero, bairro, cidade, estado, complemento)
VALUES (2, '77001-002', 'Rua Couto Magalhães', '100', 'Centro', 'Palmas', 'TO', 'Apto 12');


-- =========================
-- CARTÃO SALVO
-- =========================
-- usuario_id=2 (USER)

INSERT INTO cartao_salvo (usuario_id, nome_titular, numero_mascarado, ultimos4, validade, bandeira)
VALUES (2, 'Kay User', '**** **** **** 1234', '1234', '12/27', 'VISA');


-- =========================
-- PEDIDO
-- =========================
-- usuario_id=2 (USER), endereco_entrega_id=1, pedido auto-gerado ID=1
-- total = DualSense Black (469,90) + Xbox Robot White (379,90) = 849,80

INSERT INTO pedido (data_criacao, total, usuario_id, endereco_entrega_id, status, datacadastro, dataalteracao)
VALUES (CURRENT_TIMESTAMP, 849.80, 2, 1, 'ENTREGUE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


-- =========================
-- ITENS DO PEDIDO
-- =========================
-- pedido_id=1

INSERT INTO item_pedido (controle_id, quantidade, preco_unitario, pedido_id, datacadastro, dataalteracao)
VALUES (4,  1, 469.90, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO item_pedido (controle_id, quantidade, preco_unitario, pedido_id, datacadastro, dataalteracao)
VALUES (10, 1, 379.90, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


-- =========================
-- PAGAMENTO
-- =========================
-- pedido_id=1, via PIX

INSERT INTO pagamento (pedido_id, parcelas, valor_parcela, metodo_pagamento, status, valor, codigo_pagamento, data_criacao, datacadastro, dataalteracao)
VALUES (1, 1, 849.80, 'PIX', 'PAGO', 849.80, 'PIX-20240315-001', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
