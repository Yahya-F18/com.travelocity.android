package xs2;

import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.graphics.C3220s1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import qc3.EnumC62199a;
import sb3.EnumC68178c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelContentExperienceCardStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lxs2/j;", "", "Lxs2/b;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Lxs2/a;", "cardProperties", "<init>", "(Ljava/lang/String;ILxs2/b;Lxs2/a;)V", "d", "Lxs2/b;", "i", "()Lxs2/b;", "e", "Lxs2/a;", "b", "()Lxs2/a;", PhoneLaunchActivity.TAG, "g", "h", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs2.j */
/* loaded from: classes2.dex */
public final class EnumC83959j {

    /* renamed from: f */
    public static final EnumC83959j f346394f;

    /* renamed from: g */
    public static final EnumC83959j f346395g;

    /* renamed from: h */
    public static final EnumC83959j f346396h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC83959j[] f346397i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f346398j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextStyle textStyle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CardProperties cardProperties;

    static {
        EnumC52076d enumC52076d = EnumC52076d.f208150g;
        AbstractC52073a.e eVar = new AbstractC52073a.e(enumC52076d, null, 0, null, 14, null);
        EnumC52076d enumC52076d2 = EnumC52076d.f208149f;
        TextStyle textStyle = new TextStyle(eVar, new AbstractC52073a.c(enumC52076d2, null, 0, null, 14, null), new AbstractC52073a.d(null, null, 0, null, 15, null));
        EnumC62199a enumC62199a = EnumC62199a.f247569f;
        f346394f = new EnumC83959j("Default", 0, textStyle, new CardProperties(C3220s1.m13574a(), EnumC68178c.f272728e, true, enumC62199a, false, true));
        TextStyle textStyle2 = new TextStyle(new AbstractC52073a.e(enumC52076d, null, 0, null, 14, null), new AbstractC52073a.e(enumC52076d2, EnumC52075c.f208135f, 0, null, 12, null), new AbstractC52073a.d(null, null, 0, null, 15, null));
        float f14 = 16;
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C42759h.m134762p(f14));
        EnumC68178c enumC68178c = EnumC68178c.f272727d;
        f346395g = new EnumC83959j("Eyebrow", 1, textStyle2, new CardProperties(roundedCornerShapeM8720d, enumC68178c, false, enumC62199a, true, false));
        f346396h = new EnumC83959j("OnCanvas", 2, new TextStyle(new AbstractC52073a.e(enumC52076d, null, 0, null, 14, null), new AbstractC52073a.c(enumC52076d2, null, 0, null, 14, null), new AbstractC52073a.d(null, null, 0, null, 15, null)), new CardProperties(C2329e.m8720d(C42759h.m134762p(f14)), enumC68178c, false, enumC62199a, false, true));
        EnumC83959j[] enumC83959jArrM264276a = m264276a();
        f346397i = enumC83959jArrM264276a;
        f346398j = EnumEntriesKt.m123683a(enumC83959jArrM264276a);
    }

    public EnumC83959j(String str, int i14, TextStyle textStyle, CardProperties cardProperties) {
        this.textStyle = textStyle;
        this.cardProperties = cardProperties;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC83959j[] m264276a() {
        return new EnumC83959j[]{f346394f, f346395g, f346396h};
    }

    public static EnumC83959j valueOf(String str) {
        return (EnumC83959j) Enum.valueOf(EnumC83959j.class, str);
    }

    public static EnumC83959j[] values() {
        return (EnumC83959j[]) f346397i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CardProperties getCardProperties() {
        return this.cardProperties;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }
}
