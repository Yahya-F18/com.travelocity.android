package jq1;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CarouselStyle.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\tB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\t\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010\u0082\u0001\u0001\u0012¨\u0006\u0013"}, m122960d2 = {"Ljq1/b;", "", "", "withPeak", "", "peakWidthId", "cardSpacingId", "<init>", "(ZII)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "d", "()Z", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "numberOfVisibleCards", "Ljq1/b$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jq1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC37801b {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean withPeak;

    /* renamed from: b, reason: from kotlin metadata */
    public final int peakWidthId;

    /* renamed from: c, reason: from kotlin metadata */
    public final int cardSpacingId;

    public /* synthetic */ AbstractC37801b(boolean z14, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, i14, i15);
    }

    /* renamed from: a, reason: from getter */
    public final int getCardSpacingId() {
        return this.cardSpacingId;
    }

    /* renamed from: b */
    public abstract int getNumberOfVisibleCards();

    /* renamed from: c, reason: from getter */
    public final int getPeakWidthId() {
        return this.peakWidthId;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getWithPeak() {
        return this.withPeak;
    }

    public AbstractC37801b(boolean z14, int i14, int i15) {
        this.withPeak = z14;
        this.peakWidthId = i14;
        this.cardSpacingId = i15;
    }

    /* compiled from: CarouselStyle.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ljq1/b$a;", "Ljq1/b;", "Landroid/content/Context;", "context", "", "screenWidth", "", "withPeak", "peakWidthId", "cardSpacingId", "<init>", "(Landroid/content/Context;IZII)V", "", "d", "F", "screenWidthDp", "e", "I", "b", "()I", "numberOfVisibleCards", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jq1.b$a */
    public static final class a extends AbstractC37801b {

        /* renamed from: d, reason: from kotlin metadata */
        public final float screenWidthDp;

        /* renamed from: e, reason: from kotlin metadata */
        public final int numberOfVisibleCards;

        public /* synthetic */ a(Context context, int i14, boolean z14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, i14, (i17 & 4) != 0 ? true : z14, (i17 & 8) != 0 ? C18515R.dimen.spacing__4x : i15, (i17 & 16) != 0 ? C18515R.dimen.spacing__3x : i16);
        }

        @Override // jq1.AbstractC37801b
        /* renamed from: b, reason: from getter */
        public int getNumberOfVisibleCards() {
            return this.numberOfVisibleCards;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(@org.jetbrains.annotations.NotNull android.content.Context r2, int r3, boolean r4, int r5, int r6) throws android.content.res.Resources.NotFoundException {
            /*
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r0 = 0
                r1.<init>(r4, r5, r6, r0)
                android.content.res.Resources r4 = r2.getResources()
                android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
                float r4 = r4.density
                float r3 = (float) r3
                float r4 = r4 * r3
                r1.screenWidthDp = r4
                android.content.res.Resources r3 = r2.getResources()
                int r5 = com.expediagroup.egds.tokens.C18515R.dimen.spacing__0x__half
                float r3 = r3.getDimension(r5)
                android.content.res.Resources r5 = r2.getResources()
                int r6 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__small__max
                float r5 = r5.getDimension(r6)
                int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r5 > 0) goto L35
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 > 0) goto L35
                r2 = 2
                goto L81
            L35:
                android.content.res.Resources r3 = r2.getResources()
                int r5 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__medium__min
                float r3 = r3.getDimension(r5)
                android.content.res.Resources r5 = r2.getResources()
                int r6 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__medium__max
                float r5 = r5.getDimension(r6)
                int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                r6 = 3
                if (r5 > 0) goto L54
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 > 0) goto L54
            L52:
                r2 = r6
                goto L81
            L54:
                android.content.res.Resources r3 = r2.getResources()
                int r5 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__large__min
                float r3 = r3.getDimension(r5)
                android.content.res.Resources r5 = r2.getResources()
                int r0 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__large__max
                float r5 = r5.getDimension(r0)
                int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r5 > 0) goto L72
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 > 0) goto L72
                r2 = 4
                goto L81
            L72:
                android.content.res.Resources r2 = r2.getResources()
                int r3 = com.expediagroup.egds.tokens.C18515R.dimen.breakpoint__extra_large__min
                float r2 = r2.getDimension(r3)
                int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r2 != 0) goto L52
                r2 = 5
            L81:
                r1.numberOfVisibleCards = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jq1.AbstractC37801b.a.<init>(android.content.Context, int, boolean, int, int):void");
        }
    }
}
