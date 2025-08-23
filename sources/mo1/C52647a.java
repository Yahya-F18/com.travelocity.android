package mo1;

import androidx.compose.p019ui.focus.C3143y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentFormField.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lmo1/a;", "", "<init>", "()V", "", "fieldName", "Landroidx/compose/ui/focus/y;", "focusRequester", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/focus/y;)V", "b", "(Ljava/lang/String;)V", "", "Ljava/util/Map;", "focusRequesters", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo1.a */
/* loaded from: classes18.dex */
public final class C52647a {

    /* renamed from: a */
    @NotNull
    public static final C52647a f210713a = new C52647a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, C3143y> focusRequesters = new LinkedHashMap();

    /* renamed from: c */
    public static final int f210715c = 8;

    /* renamed from: a */
    public final void m165389a(String fieldName, @NotNull C3143y focusRequester) {
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        focusRequesters.put(fieldName, focusRequester);
    }

    /* renamed from: b */
    public final void m165390b(@NotNull String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        C3143y c3143y = focusRequesters.get(fieldName);
        if (c3143y != null) {
            c3143y.m13095g();
        }
    }
}
