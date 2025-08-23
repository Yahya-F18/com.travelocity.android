package cf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamSingleSelectPillStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB'\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\u0082\u0001\u0001\r¨\u0006\u000e"}, m122960d2 = {"Lcf3/c;", "", "", "scrollable", "centered", "bordersEnabled", "<init>", "(ZZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Lcf3/c$a;", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: cf3.c */
/* loaded from: classes9.dex */
public abstract class AbstractC8147c {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean scrollable;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean centered;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean bordersEnabled;

    /* compiled from: EGDSTeamSingleSelectPillStyle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcf3/c$a;", "Lcf3/c;", "<init>", "()V", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cf3.c$a */
    public static final class a extends AbstractC8147c {

        /* renamed from: d */
        @NotNull
        public static final a f41816d = new a();

        public a() {
            super(false, false, false, 7, null);
        }
    }

    public /* synthetic */ AbstractC8147c(boolean z14, boolean z15, boolean z16, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, z16);
    }

    /* renamed from: a, reason: from getter */
    public boolean getBordersEnabled() {
        return this.bordersEnabled;
    }

    /* renamed from: b, reason: from getter */
    public boolean getCentered() {
        return this.centered;
    }

    /* renamed from: c, reason: from getter */
    public boolean getScrollable() {
        return this.scrollable;
    }

    public AbstractC8147c(boolean z14, boolean z15, boolean z16) {
        this.scrollable = z14;
        this.centered = z15;
        this.bordersEnabled = z16;
    }

    public /* synthetic */ AbstractC8147c(boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, null);
    }
}
