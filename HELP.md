docker run -d \
--name ollama-qwen \
-p 11434:11434 \
-v ollama-models:/root/.ollama \
ollama/ollama:latest


docker exec -it ollama-qwen \
ollama pull qwen2.5:1.5b


docker exec -it ollama-qwen \
ollama run qwen2.5:1.5b
