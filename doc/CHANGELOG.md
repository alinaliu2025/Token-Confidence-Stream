# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2025.02.06

### Added

- Designed a TokenConfidenceStream component
- Designed a Agent Memory Ledger component
- Designed a HallucinationRiskEstimator component

## 2026.02.25

### Added

- Designed a proof of concept for AgentMemoryLedger component
- Implemented Record internal class and example representation (Map from agentId to Sequence of records)
- Demonstrated functionality in main method with sample records
### Updated
- Refined design to clarify kernel methods (addRecord, removeOldestRecord, size, clearAgent, clearAll)
- Added sample secondary methods (getMostRecent, containsContent) to show extensibility