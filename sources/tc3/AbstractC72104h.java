package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkIconType.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0004\u0006\n\u000b\fB\u0015\b\u0004\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Ltc3/h;", "", "", "drawableRes", "<init>", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "getDrawableRes", "()Ljava/lang/Integer;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ltc3/h$b;", "Ltc3/h$c;", "Ltc3/h$d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.h */
/* loaded from: classes7.dex */
public abstract class AbstractC72104h {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Integer drawableRes;

    /* compiled from: EGDSLinkIconType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ltc3/h$a;", "", "<init>", "()V", "", "ordinal", "drawableRes", "Ltc3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/Integer;)Ltc3/h;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC72104h m224990a(int ordinal, Integer drawableRes) {
            return (drawableRes == null || drawableRes.intValue() == 0) ? c.f289072c : ordinal == 1 ? new b(drawableRes.intValue()) : ordinal == 2 ? new d(drawableRes.intValue()) : c.f289072c;
        }

        public Companion() {
        }
    }

    /* compiled from: EGDSLinkIconType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ltc3/h$b;", "Ltc3/h;", "", "resource", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.h$b */
    public static final class b extends AbstractC72104h {

        /* renamed from: c, reason: from kotlin metadata */
        public final int resource;

        public b(int i14) {
            super(Integer.valueOf(i14), null);
            this.resource = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getResource() {
            return this.resource;
        }
    }

    /* compiled from: EGDSLinkIconType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ltc3/h$c;", "Ltc3/h;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.h$c */
    public static final class c extends AbstractC72104h {

        /* renamed from: c */
        @NotNull
        public static final c f289072c = new c();

        /* JADX WARN: Multi-variable type inference failed */
        public c() {
            super(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: EGDSLinkIconType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ltc3/h$d;", "Ltc3/h;", "", "resource", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.h$d */
    public static final class d extends AbstractC72104h {

        /* renamed from: c, reason: from kotlin metadata */
        public final int resource;

        public d(int i14) {
            super(Integer.valueOf(i14), null);
            this.resource = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getResource() {
            return this.resource;
        }
    }

    public /* synthetic */ AbstractC72104h(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(num);
    }

    public AbstractC72104h(Integer num) {
        this.drawableRes = num;
    }

    public /* synthetic */ AbstractC72104h(Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, null);
    }
}
