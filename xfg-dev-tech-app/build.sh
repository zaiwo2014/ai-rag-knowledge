# 兼容 arm 构建镜像 到 linux_x86 使用
docker buildx build --platform linux/amd64 -t zaiwo/ai-rag-knowledge:1.0-SNAPSHOT -f ./Dockerfile .
