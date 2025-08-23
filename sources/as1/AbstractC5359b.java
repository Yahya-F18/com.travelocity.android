package as1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsType.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m122960d2 = {"Las1/b;", "", "", "rawValue", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Las1/b$a;", "Las1/b$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC5359b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AnalyticsType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Las1/b$a;", "Las1/b;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as1.b$a */
    public static final class a extends AbstractC5359b {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String linkName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String linkName) {
            super(vr0.f205000g.getRawValue(), null);
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            this.linkName = linkName;
        }

        @Override // as1.AbstractC5359b
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getLinkName() {
            return this.linkName;
        }
    }

    /* compiled from: AnalyticsType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Las1/b$b;", "Las1/b;", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as1.b$b */
    public static final class b extends AbstractC5359b {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String event;

        /* renamed from: c, reason: from kotlin metadata */
        public final String linkName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String event, String str) {
            super(vr0.f205001h.getRawValue(), null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            this.linkName = str;
        }

        @Override // as1.AbstractC5359b
        /* renamed from: a, reason: from getter */
        public String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getEvent() {
            return this.event;
        }
    }

    public /* synthetic */ AbstractC5359b(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* renamed from: a */
    public abstract String getLinkName();

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }

    public AbstractC5359b(String str) {
        this.rawValue = str;
    }
}
