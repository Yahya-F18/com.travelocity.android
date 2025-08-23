package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PropertyTypesOffersView.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/q33;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class q33 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198150f;

    /* renamed from: g */
    public static final q33 f198151g = new q33("FULL_BLEED", 0, "FULL_BLEED");

    /* renamed from: h */
    public static final q33 f198152h = new q33("IMAGE_GALLERY", 1, "IMAGE_GALLERY");

    /* renamed from: i */
    public static final q33 f198153i = new q33("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ q33[] f198154j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f198155k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertyTypesOffersView.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/q33$a;", "", "<init>", "()V", "", "Lmd0/q33;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/q33;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/q33;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.q33$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<q33> m155993a() {
            return C41063f.m123530q(q33.f198151g, q33.f198152h);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m155994b() {
            return q33.f198150f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final q33[] m155995c() {
            return (q33[]) m155993a().toArray(new q33[0]);
        }

        @NotNull
        /* renamed from: d */
        public final q33 m155996d(@NotNull String rawValue) {
            q33 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<q33> it = q33.m155991i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            q33 q33Var = next;
            return q33Var == null ? q33.f198153i : q33Var;
        }

        public Companion() {
        }
    }

    static {
        q33[] q33VarArrM155989a = m155989a();
        f198154j = q33VarArrM155989a;
        f198155k = EnumEntriesKt.m123683a(q33VarArrM155989a);
        INSTANCE = new Companion(null);
        f198150f = new C46474g0("PropertyTypesOffersView", C41063f.m123530q("FULL_BLEED", "IMAGE_GALLERY"));
    }

    public q33(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ q33[] m155989a() {
        return new q33[]{f198151g, f198152h, f198153i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<q33> m155991i() {
        return f198155k;
    }

    public static q33 valueOf(String str) {
        return (q33) Enum.valueOf(q33.class, str);
    }

    public static q33[] values() {
        return (q33[]) f198154j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
