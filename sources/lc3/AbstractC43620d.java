package lc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDateSelectorType.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Llc3/d;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Llc3/d$a;", "Llc3/d$b;", "Llc3/d$c;", "Llc3/d$d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: lc3.d */
/* loaded from: classes7.dex */
public abstract class AbstractC43620d {

    /* compiled from: EGDSDateSelectorType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Llc3/d$a;", "Llc3/d;", "", "dismissOnGesture", CardElement.JSON_PROPERTY_PADDED, "<init>", "(ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: lc3.d$a */
    public static final class a extends AbstractC43620d {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean dismissOnGesture;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean padded;

        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            boolean z14 = false;
            this(z14, z14, 3, null);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDismissOnGesture() {
            return this.dismissOnGesture;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getPadded() {
            return this.padded;
        }

        public /* synthetic */ a(boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15);
        }

        public a(boolean z14, boolean z15) {
            super(null);
            this.dismissOnGesture = z14;
            this.padded = z15;
        }
    }

    /* compiled from: EGDSDateSelectorType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llc3/d$b;", "Llc3/d;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: lc3.d$b */
    public static final class b extends AbstractC43620d {

        /* renamed from: a */
        @NotNull
        public static final b f174689a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: EGDSDateSelectorType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Llc3/d$c;", "Llc3/d;", "", CardElement.JSON_PROPERTY_PADDED, "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: lc3.d$c */
    public static final class c extends AbstractC43620d {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean padded;

        public c() {
            this(false, 1, null);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getPadded() {
            return this.padded;
        }

        public /* synthetic */ c(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }

        public c(boolean z14) {
            super(null);
            this.padded = z14;
        }
    }

    /* compiled from: EGDSDateSelectorType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Llc3/d$d;", "Llc3/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", CardElement.JSON_PROPERTY_PADDED, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: lc3.d$d */
    public static final class d extends AbstractC43620d {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean padded;

        /* renamed from: a, reason: from getter */
        public final boolean getPadded() {
            return this.padded;
        }
    }

    public /* synthetic */ AbstractC43620d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC43620d() {
    }
}
