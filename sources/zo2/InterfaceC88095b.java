package zo2;

import bp2.DatePickerData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorEffect.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lzo2/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lzo2/b$a;", "Lzo2/b$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zo2.b */
/* loaded from: classes2.dex */
public interface InterfaceC88095b {

    /* compiled from: DateSelectorEffect.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lzo2/b$a;", "Lzo2/b;", "", "startDate", "endDate", "Lbp2/a;", "datePickerData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbp2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "Lbp2/a;", "()Lbp2/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.b$a */
    public static final class a implements InterfaceC88095b {

        /* renamed from: a, reason: from kotlin metadata */
        public final String startDate;

        /* renamed from: b, reason: from kotlin metadata */
        public final String endDate;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DatePickerData datePickerData;

        public a(String str, String str2, @NotNull DatePickerData datePickerData) {
            Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
            this.startDate = str;
            this.endDate = str2;
            this.datePickerData = datePickerData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DatePickerData getDatePickerData() {
            return this.datePickerData;
        }

        /* renamed from: b, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        /* renamed from: c, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }
    }

    /* compiled from: DateSelectorEffect.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lzo2/b$b;", "Lzo2/b;", "Lbp2/a;", "datePickerData", "<init>", "(Lbp2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/a;", "()Lbp2/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.b$b */
    public static final class b implements InterfaceC88095b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DatePickerData datePickerData;

        public b(@NotNull DatePickerData datePickerData) {
            Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
            this.datePickerData = datePickerData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DatePickerData getDatePickerData() {
            return this.datePickerData;
        }
    }
}
