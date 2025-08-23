package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolbarAttributesV2.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lnd3/t;", "", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.t */
/* loaded from: classes7.dex */
public final class EnumC54971t {

    /* renamed from: e */
    public static final EnumC54971t f217475e = new EnumC54971t("BACK", 0, C18376R.drawable.icon__arrow_back);

    /* renamed from: f */
    public static final EnumC54971t f217476f = new EnumC54971t("CLOSE", 1, C18376R.drawable.icon__close);

    /* renamed from: g */
    public static final EnumC54971t f217477g = new EnumC54971t("EXPAND", 2, C18376R.drawable.icon__expand_less);

    /* renamed from: h */
    public static final EnumC54971t f217478h = new EnumC54971t("COLLAPSE", 3, C18376R.drawable.icon__expand_more);

    /* renamed from: i */
    public static final /* synthetic */ EnumC54971t[] f217479i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f217480j;

    /* renamed from: d, reason: from kotlin metadata */
    public final int icon;

    static {
        EnumC54971t[] enumC54971tArrM171099a = m171099a();
        f217479i = enumC54971tArrM171099a;
        f217480j = EnumEntriesKt.m123683a(enumC54971tArrM171099a);
    }

    public EnumC54971t(String str, int i14, int i15) {
        this.icon = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54971t[] m171099a() {
        return new EnumC54971t[]{f217475e, f217476f, f217477g, f217478h};
    }

    public static EnumC54971t valueOf(String str) {
        return (EnumC54971t) Enum.valueOf(EnumC54971t.class, str);
    }

    public static EnumC54971t[] values() {
        return (EnumC54971t[]) f217479i.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }
}
