package d53;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81563b;

/* compiled from: EGViewHeadingViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Ld53/e;", "Ld53/d;", "", "title", "subTitle", "Lx43/b;", "rightActionItem", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lx43/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getTitle", "e", "getSubTitle", PhoneLaunchActivity.TAG, "Lx43/b;", "getRightActionItem", "()Lx43/b;", "g", "getTag", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d53.e, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ViewHeadingViewModel implements InterfaceC21277d {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String subTitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InterfaceViewOnClickListenerC81563b rightActionItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String tag;

    public ViewHeadingViewModel(@NotNull String title, String str, InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subTitle = str;
        this.rightActionItem = interfaceViewOnClickListenerC81563b;
        this.tag = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewHeadingViewModel)) {
            return false;
        }
        ViewHeadingViewModel viewHeadingViewModel = (ViewHeadingViewModel) other;
        return Intrinsics.m123810e(this.title, viewHeadingViewModel.title) && Intrinsics.m123810e(this.subTitle, viewHeadingViewModel.subTitle) && Intrinsics.m123810e(this.rightActionItem, viewHeadingViewModel.rightActionItem) && Intrinsics.m123810e(this.tag, viewHeadingViewModel.tag);
    }

    @Override // d53.InterfaceC21277d
    public InterfaceViewOnClickListenerC81563b getRightActionItem() {
        return this.rightActionItem;
    }

    @Override // d53.InterfaceC21277d
    public String getSubTitle() {
        return this.subTitle;
    }

    @Override // d53.InterfaceC21277d
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b = this.rightActionItem;
        int iHashCode3 = (iHashCode2 + (interfaceViewOnClickListenerC81563b == null ? 0 : interfaceViewOnClickListenerC81563b.hashCode())) * 31;
        String str2 = this.tag;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ViewHeadingViewModel(title=" + this.title + ", subTitle=" + this.subTitle + ", rightActionItem=" + this.rightActionItem + ", tag=" + this.tag + ")";
    }
}
