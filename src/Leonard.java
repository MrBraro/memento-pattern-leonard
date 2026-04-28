class Leonard {
    private String currentMemory;

    public void setMemory(String memory) {
        this.currentMemory = memory;
    }

    public MemorySnapshot saveMemory() {
        return new MemorySnapshot(currentMemory);
    }

    public void restoreMemory(MemorySnapshot memento) {
        this.currentMemory = memento.getState();
    }

    public String getMemory() {
        return currentMemory;
    }
}
