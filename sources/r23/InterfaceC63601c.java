package r23;

import com.expedia.bookings.data.DrawableResource;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lr23/c;", "Lc53/p;", "", "getHeading", "()Ljava/lang/CharSequence;", "heading", "getSubHeading", "subHeading", "Lcom/expedia/bookings/data/DrawableResource;", "getSubHeadingIcon", "()Lcom/expedia/bookings/data/DrawableResource;", "subHeadingIcon", "", "Lj23/d;", "getItems", "()Ljava/util/List;", "items", "", "getMinHeight", "()Ljava/lang/Integer;", "minHeight", "getStartPadding", "()I", "startPadding", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r23.c */
/* loaded from: classes3.dex */
public interface InterfaceC63601c extends InterfaceC7551p {
    CharSequence getHeading();

    @NotNull
    List<AbstractC36062d<?>> getItems();

    Integer getMinHeight();

    int getStartPadding();

    CharSequence getSubHeading();

    DrawableResource getSubHeadingIcon();
}
