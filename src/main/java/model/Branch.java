package model;

public enum Branch {

    THANE("Thane","THA0001110"),
    GHANSOLI("Ghansoli","GHA0001111"),
    VASHI("Vashi","VAS00011102");

    private final String branchName;
    private final String ifsc;

    Branch(String branchName, String ifsc) {

        this.branchName = branchName;
        this.ifsc = ifsc;
    }

    public String getBranchName() {
        return branchName;
    }

    public String getIfsc() {
        return ifsc;
    }
}
