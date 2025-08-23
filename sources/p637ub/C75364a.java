package p637ub;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: ub.a */
/* loaded from: classes12.dex */
public final class C75364a {

    /* renamed from: b */
    public static final Locale f305156b = Locale.US;

    /* renamed from: a */
    public final DecimalFormat f305157a;

    public C75364a() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(f305156b);
        this.f305157a = decimalFormat;
        decimalFormat.applyPattern("###.##");
    }
}
