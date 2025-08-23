package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: QuickAccessFilterPillData.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\u0006B\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lhr2/v0;", "", "Lke/l;", "selectAnalytics", "<init>", "(Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "b", "Lhr2/v0$a;", "Lhr2/v0$b;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.v0 */
/* loaded from: classes2.dex */
public abstract class AbstractC32873v0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final ClientSideAnalytics selectAnalytics;

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhr2/v0$a;", "Lhr2/v0;", "Lke/l;", "selectAnalytics", "deselectAnalytics", "<init>", "(Lke/l;Lke/l;)V", "b", "Lke/l;", "()Lke/l;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.v0$a */
    public static final class a extends AbstractC32873v0 {

        /* renamed from: b, reason: from kotlin metadata */
        public final ClientSideAnalytics deselectAnalytics;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: b, reason: from getter */
        public final ClientSideAnalytics getDeselectAnalytics() {
            return this.deselectAnalytics;
        }

        public /* synthetic */ a(ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : clientSideAnalytics, (i14 & 2) != 0 ? null : clientSideAnalytics2);
        }

        public a(ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
            super(clientSideAnalytics, null);
            this.deselectAnalytics = clientSideAnalytics2;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lhr2/v0$b;", "Lhr2/v0;", "Lke/l;", "selectAnalytics", "<init>", "(Lke/l;)V", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.v0$b */
    public static final class b extends AbstractC32873v0 {
        public b(ClientSideAnalytics clientSideAnalytics) {
            super(clientSideAnalytics, null);
        }
    }

    public /* synthetic */ AbstractC32873v0(ClientSideAnalytics clientSideAnalytics, DefaultConstructorMarker defaultConstructorMarker) {
        this(clientSideAnalytics);
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    public AbstractC32873v0(ClientSideAnalytics clientSideAnalytics) {
        this.selectAnalytics = clientSideAnalytics;
    }
}
