package mg.ivo.framework;

/** Cle de routage : une URL et un verbe HTTP. */
public class CleRoute {

    private final String url;
    private final Verbe verbe;

    public CleRoute(String url, Verbe verbe) {
        this.url = url;
        this.verbe = verbe;
    }

    public String getUrl() {
        return url;
    }

    public Verbe getVerbe() {
        return verbe;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }
        if (!(autre instanceof CleRoute)) {
            return false;
        }
        CleRoute cle = (CleRoute) autre;
        return url.equals(cle.url) && (verbe == Verbe.TOUS || cle.verbe == Verbe.TOUS || verbe == cle.verbe);
    }

    @Override
    public int hashCode() {
        return url.hashCode();
    }
}
