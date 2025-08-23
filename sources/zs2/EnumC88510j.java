package zs2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelContentHeroBannerStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lzs2/j;", "", "Lzs2/c;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "<init>", "(Ljava/lang/String;ILzs2/c;)V", "d", "Lzs2/c;", "b", "()Lzs2/c;", "e", PhoneLaunchActivity.TAG, "g", "h", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zs2.j */
/* loaded from: classes2.dex */
public final class EnumC88510j {

    /* renamed from: e */
    public static final EnumC88510j f366390e;

    /* renamed from: f */
    public static final EnumC88510j f366391f;

    /* renamed from: g */
    public static final EnumC88510j f366392g;

    /* renamed from: h */
    public static final EnumC88510j f366393h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC88510j[] f366394i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f366395j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextStyle textStyle;

    static {
        C88502b c88502b = C88502b.f366373a;
        f366390e = new EnumC88510j("Default", 0, c88502b.m278381a());
        f366391f = new EnumC88510j("HighProminence", 1, c88502b.m278381a());
        f366392g = new EnumC88510j("MediumProminence", 2, c88502b.m278381a());
        f366393h = new EnumC88510j("LowProminenceLeading", 3, c88502b.m278381a());
        EnumC88510j[] enumC88510jArrM278393a = m278393a();
        f366394i = enumC88510jArrM278393a;
        f366395j = EnumEntriesKt.m123683a(enumC88510jArrM278393a);
    }

    public EnumC88510j(String str, int i14, TextStyle textStyle) {
        this.textStyle = textStyle;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88510j[] m278393a() {
        return new EnumC88510j[]{f366390e, f366391f, f366392g, f366393h};
    }

    public static EnumC88510j valueOf(String str) {
        return (EnumC88510j) Enum.valueOf(EnumC88510j.class, str);
    }

    public static EnumC88510j[] values() {
        return (EnumC88510j[]) f366394i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }
}
