package pz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WhitelistedCoreExperiments.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lpz2/j;", "Lpz2/e;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.j */
/* loaded from: classes2.dex */
public final class EnumC61723j implements InterfaceC61718e {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC61723j f245448f = new EnumC61723j("LogDurationTimeInTelemetry", 0, "56474");

    /* renamed from: g */
    public static final EnumC61723j f245449g = new EnumC61723j("TnLAndroidShareduiBatchingFeatureGate", 1, "46747");

    /* renamed from: h */
    public static final /* synthetic */ EnumC61723j[] f245450h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f245451i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* compiled from: WhitelistedCoreExperiments.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lpz2/j$a;", "", "<init>", "()V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pz2.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m192524a() {
            EnumEntries<EnumC61723j> enumEntriesM192523b = EnumC61723j.m192523b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(enumEntriesM192523b, 10));
            Iterator<EnumC61723j> it = enumEntriesM192523b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    static {
        EnumC61723j[] enumC61723jArrM192522a = m192522a();
        f245450h = enumC61723jArrM192522a;
        f245451i = EnumEntriesKt.m123683a(enumC61723jArrM192522a);
        INSTANCE = new Companion(null);
    }

    public EnumC61723j(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61723j[] m192522a() {
        return new EnumC61723j[]{f245448f, f245449g};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC61723j> m192523b() {
        return f245451i;
    }

    public static EnumC61723j valueOf(String str) {
        return (EnumC61723j) Enum.valueOf(EnumC61723j.class, str);
    }

    public static EnumC61723j[] values() {
        return (EnumC61723j[]) f245450h.clone();
    }

    @Override // pz2.InterfaceC61718e
    @NotNull
    public String getId() {
        return this.id;
    }
}
