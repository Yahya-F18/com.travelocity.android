package cd2;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u0005\t\n\u000b\f\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcd2/l;", "", "Lmd3/c;", "value", "<init>", "(Lmd3/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd3/c;", "()Lmd3/c;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Lcd2/l$b;", "Lcd2/l$c;", "Lcd2/l$d;", "Lcd2/l$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.l */
/* loaded from: classes19.dex */
public abstract class AbstractC7926l {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC52075c value;

    /* compiled from: LodgingPropertyListingData.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcd2/l$a;", "", "<init>", "()V", "", "value", "Lcd2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lcd2/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        /* renamed from: a */
        public final AbstractC7926l m32575a(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -2032180703:
                        if (value.equals(OneKeyLoyaltyFragment.DEFAULT)) {
                            return b.f40709c;
                        }
                        break;
                    case 1530431993:
                        if (value.equals("POSITIVE")) {
                            return e.f40712c;
                        }
                        break;
                    case 1703738421:
                        if (value.equals("NEGATIVE")) {
                            return d.f40711c;
                        }
                        break;
                    case 1971979644:
                        if (value.equals("EMPHASIS")) {
                            return c.f40710c;
                        }
                        break;
                }
            }
            return b.f40709c;
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingPropertyListingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/l$b;", "Lcd2/l;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.l$b */
    public static final class b extends AbstractC7926l {

        /* renamed from: c */
        @NotNull
        public static final b f40709c = new b();

        public b() {
            super(EnumC52075c.f208134e, null);
        }
    }

    /* compiled from: LodgingPropertyListingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/l$c;", "Lcd2/l;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.l$c */
    public static final class c extends AbstractC7926l {

        /* renamed from: c */
        @NotNull
        public static final c f40710c = new c();

        public c() {
            super(EnumC52075c.f208135f, null);
        }
    }

    /* compiled from: LodgingPropertyListingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/l$d;", "Lcd2/l;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.l$d */
    public static final class d extends AbstractC7926l {

        /* renamed from: c */
        @NotNull
        public static final d f40711c = new d();

        public d() {
            super(EnumC52075c.f208137h, null);
        }
    }

    /* compiled from: LodgingPropertyListingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/l$e;", "Lcd2/l;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.l$e */
    public static final class e extends AbstractC7926l {

        /* renamed from: c */
        @NotNull
        public static final e f40712c = new e();

        public e() {
            super(EnumC52075c.f208136g, null);
        }
    }

    public /* synthetic */ AbstractC7926l(EnumC52075c enumC52075c, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC52075c);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC52075c getValue() {
        return this.value;
    }

    public AbstractC7926l(EnumC52075c enumC52075c) {
        this.value = enumC52075c;
    }
}
