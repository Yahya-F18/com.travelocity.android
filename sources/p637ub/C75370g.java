package p637ub;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: ub.g */
/* loaded from: classes12.dex */
public final class C75370g {

    /* renamed from: b */
    public static final Locale f305184b = Locale.US;

    /* renamed from: a */
    public final DecimalFormat f305185a;

    public C75370g() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(f305184b);
        this.f305185a = decimalFormat;
        decimalFormat.applyPattern("###.##");
    }
}
