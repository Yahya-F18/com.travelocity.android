package u43;

import com.egcomponents.timeline.views.EGTimelineView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTimelineViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lu43/a;", "Lj23/o;", "Lu43/c;", "Lcom/egcomponents/timeline/views/EGTimelineView;", "EGTimelineView", "<init>", "(Lcom/egcomponents/timeline/views/EGTimelineView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lu43/c;)V", "d", "Lcom/egcomponents/timeline/views/EGTimelineView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u43.a */
/* loaded from: classes3.dex */
public final class C74768a extends AbstractC36073o<InterfaceC74770c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGTimelineView EGTimelineView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74768a(@NotNull EGTimelineView EGTimelineView) {
        super(EGTimelineView);
        Intrinsics.checkNotNullParameter(EGTimelineView, "EGTimelineView");
        this.EGTimelineView = EGTimelineView;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC74770c viewModel) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.EGTimelineView.setTimeline(viewModel.m235057a());
    }
}
