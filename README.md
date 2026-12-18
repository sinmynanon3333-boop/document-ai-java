# DocuMind AI

**Understand Your Documents, Intelligently**

A local desktop app built with Java that lets you chat with your PDF documents. Import a PDF, ask questions, and get answers with references to the original pages. Everything runs on your machine, so your documents never leave your device.

> **Status:** Work in progress. The JavaFX interface is done, and the AI features are next.

## Tech Stack

Java 21 · JavaFX · LangChain4j · Ollama · Apache Tika · SQLite · Maven

## How It Works

1. Import a PDF and extract its text.
2. Split the text into chunks and convert them to embeddings.
3. Ask a question, and semantic search finds the relevant chunks.
4. A local LLM answers, with page references.

## Run

Requires JDK 21 and Maven.

```bash
git clone https://github.com/sinmynanon3333-boop/document-ai-java.git
cd documind-ai
mvn clean compile javafx:run
```

## Roadmap

- [x] JavaFX UI and blue/white theme
- [ ] PDF import and text extraction
- [ ] Embeddings and vector search
- [ ] Question answering with Ollama
- [ ] Page references and summarization