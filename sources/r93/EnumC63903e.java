package r93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamToolBarAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lr93/e;", "", "", SpacingElement.JSON_PROPERTY_MARGIN, "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "app-shell_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r93.e */
/* loaded from: classes7.dex */
public final class EnumC63903e {

    /* renamed from: e */
    public static final EnumC63903e f254813e = new EnumC63903e("SMALL", 0, C18376R.dimen.spacing__2x);

    /* renamed from: f */
    public static final EnumC63903e f254814f = new EnumC63903e("LARGE", 1, C18376R.dimen.spacing__8x);

    /* renamed from: g */
    public static final /* synthetic */ EnumC63903e[] f254815g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f254816h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int margin;

    static {
        EnumC63903e[] enumC63903eArrM198748a = m198748a();
        f254815g = enumC63903eArrM198748a;
        f254816h = EnumEntriesKt.m123683a(enumC63903eArrM198748a);
    }

    public EnumC63903e(String str, int i14, int i15) {
        this.margin = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63903e[] m198748a() {
        return new EnumC63903e[]{f254813e, f254814f};
    }

    public static EnumC63903e valueOf(String str) {
        return (EnumC63903e) Enum.valueOf(EnumC63903e.class, str);
    }

    public static EnumC63903e[] values() {
        return (EnumC63903e[]) f254815g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getMargin() {
        return this.margin;
    }
}
