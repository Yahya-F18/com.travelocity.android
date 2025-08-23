package sa3;

import androidx.compose.foundation.layout.C2008g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lsa3/c;", "", "Landroidx/compose/foundation/layout/g$m;", "arrangement", "<init>", "(Ljava/lang/String;ILandroidx/compose/foundation/layout/g$m;)V", "d", "Landroidx/compose/foundation/layout/g$m;", "b", "()Landroidx/compose/foundation/layout/g$m;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sa3.c */
/* loaded from: classes7.dex */
public final class EnumC68130c {

    /* renamed from: e */
    public static final EnumC68130c f272516e;

    /* renamed from: f */
    public static final EnumC68130c f272517f;

    /* renamed from: g */
    public static final EnumC68130c f272518g;

    /* renamed from: h */
    public static final EnumC68130c f272519h;

    /* renamed from: i */
    public static final EnumC68130c f272520i;

    /* renamed from: j */
    public static final EnumC68130c f272521j;

    /* renamed from: k */
    public static final /* synthetic */ EnumC68130c[] f272522k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f272523l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2008g.m arrangement;

    static {
        C2008g c2008g = C2008g.f10113a;
        f272516e = new EnumC68130c("Center", 0, c2008g.m7421b());
        f272517f = new EnumC68130c("Start", 1, c2008g.m7427h());
        f272518g = new EnumC68130c("End", 2, c2008g.m7420a());
        f272519h = new EnumC68130c("SpaceEvenly", 3, c2008g.m7425f());
        f272520i = new EnumC68130c("SpaceBetween", 4, c2008g.m7424e());
        f272521j = new EnumC68130c("SpaceAround", 5, c2008g.m7423d());
        EnumC68130c[] enumC68130cArrM213828a = m213828a();
        f272522k = enumC68130cArrM213828a;
        f272523l = EnumEntriesKt.m123683a(enumC68130cArrM213828a);
    }

    public EnumC68130c(String str, int i14, C2008g.m mVar) {
        this.arrangement = mVar;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68130c[] m213828a() {
        return new EnumC68130c[]{f272516e, f272517f, f272518g, f272519h, f272520i, f272521j};
    }

    public static EnumC68130c valueOf(String str) {
        return (EnumC68130c) Enum.valueOf(EnumC68130c.class, str);
    }

    public static EnumC68130c[] values() {
        return (EnumC68130c[]) f272522k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C2008g.m getArrangement() {
        return this.arrangement;
    }
}
