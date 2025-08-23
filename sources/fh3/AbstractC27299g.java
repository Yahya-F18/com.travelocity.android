package fh3;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingTemplateEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\n\u0007B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m122960d2 = {"Lfh3/g;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "", "templateID", "urlString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Lfh3/g$a;", "Lfh3/g$b;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.g */
/* loaded from: classes6.dex */
public abstract class AbstractC27299g implements SystemEvent {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String templateID;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String urlString;

    /* compiled from: MerchandisingTemplateEvent.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfh3/g$a;", "Lfh3/g;", "", "templateID", "urlString", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "d", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "e", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", BranchConstants.BRANCH_EVENT_LEVEL, "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fh3.g$a */
    public static final class a extends AbstractC27299g {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Throwable error;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String name;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final SystemEventLogLevel level;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String templateID, @NotNull String urlString, @NotNull Throwable error) {
            super(templateID, urlString, null);
            Intrinsics.checkNotNullParameter(templateID, "templateID");
            Intrinsics.checkNotNullParameter(urlString, "urlString");
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
            this.name = "MerchandisingTemplateError";
            this.level = SystemEventLogLevel.ERROR;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return this.name;
        }
    }

    /* compiled from: MerchandisingTemplateEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lfh3/g$b;", "Lfh3/g;", "", "templateID", "urlString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "d", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", BranchConstants.BRANCH_EVENT_LEVEL, "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fh3.g$b */
    public static final class b extends AbstractC27299g {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String name;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final SystemEventLogLevel level;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String templateID, @NotNull String urlString) {
            super(templateID, urlString, null);
            Intrinsics.checkNotNullParameter(templateID, "templateID");
            Intrinsics.checkNotNullParameter(urlString, "urlString");
            this.name = "MerchandisingTemplateLoaded";
            this.level = SystemEventLogLevel.INFO;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return this.name;
        }
    }

    public /* synthetic */ AbstractC27299g(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTemplateID() {
        return this.templateID;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUrlString() {
        return this.urlString;
    }

    public AbstractC27299g(String str, String str2) {
        this.templateID = str;
        this.urlString = str2;
    }
}
