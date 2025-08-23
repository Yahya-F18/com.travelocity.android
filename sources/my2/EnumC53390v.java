package my2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CoachMarkType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lmy2/v;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: my2.v */
/* loaded from: classes2.dex */
public final class EnumC53390v {

    /* renamed from: e */
    public static final EnumC53390v f214031e = new EnumC53390v("CHAT_GTP", 0, "chat_gpt");

    /* renamed from: f */
    public static final EnumC53390v f214032f = new EnumC53390v("BEX_AI", 1, "bex_ai");

    /* renamed from: g */
    public static final /* synthetic */ EnumC53390v[] f214033g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f214034h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String key;

    static {
        EnumC53390v[] enumC53390vArrM167314a = m167314a();
        f214033g = enumC53390vArrM167314a;
        f214034h = EnumEntriesKt.m123683a(enumC53390vArrM167314a);
    }

    public EnumC53390v(String str, int i14, String str2) {
        this.key = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53390v[] m167314a() {
        return new EnumC53390v[]{f214031e, f214032f};
    }

    public static EnumC53390v valueOf(String str) {
        return (EnumC53390v) Enum.valueOf(EnumC53390v.class, str);
    }

    public static EnumC53390v[] values() {
        return (EnumC53390v[]) f214033g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getKey() {
        return this.key;
    }
}
