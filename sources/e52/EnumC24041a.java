package e52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsActionButton.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Le52/a;", "", "Lxb3/k;", "type", "<init>", "(Ljava/lang/String;ILxb3/k;)V", "d", "Lxb3/k;", "b", "()Lxb3/k;", "e", PhoneLaunchActivity.TAG, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.a */
/* loaded from: classes19.dex */
public final class EnumC24041a {

    /* renamed from: e */
    public static final EnumC24041a f84777e;

    /* renamed from: f */
    public static final EnumC24041a f84778f;

    /* renamed from: g */
    public static final EnumC24041a f84779g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC24041a[] f84780h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f84781i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC82441k type;

    static {
        AbstractC82441k.Companion companion = AbstractC82441k.INSTANCE;
        f84777e = new EnumC24041a("PRIMARY", 0, AbstractC82441k.Companion.m260426b(companion, 0, null, null, 6, null));
        f84778f = new EnumC24041a("SECONDARY", 1, AbstractC82441k.Companion.m260426b(companion, 1, null, null, 6, null));
        f84779g = new EnumC24041a("TERTIARY", 2, AbstractC82441k.Companion.m260426b(companion, 5, null, null, 6, null));
        EnumC24041a[] enumC24041aArrM70794a = m70794a();
        f84780h = enumC24041aArrM70794a;
        f84781i = EnumEntriesKt.m123683a(enumC24041aArrM70794a);
    }

    public EnumC24041a(String str, int i14, AbstractC82441k abstractC82441k) {
        this.type = abstractC82441k;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24041a[] m70794a() {
        return new EnumC24041a[]{f84777e, f84778f, f84779g};
    }

    public static EnumC24041a valueOf(String str) {
        return (EnumC24041a) Enum.valueOf(EnumC24041a.class, str);
    }

    public static EnumC24041a[] values() {
        return (EnumC24041a[]) f84780h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC82441k getType() {
        return this.type;
    }
}
