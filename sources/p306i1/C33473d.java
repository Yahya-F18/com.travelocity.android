package p306i1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p306i1.AbstractC33474e;

/* compiled from: PathBuilder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J=\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010 \u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0019J-\u0010!\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020$0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Li1/d;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li1/d;", "", "x", "y", "h", "(FF)Li1/d;", PhoneLaunchActivity.TAG, "dx", "dy", "g", "e", "(F)Li1/d;", "j", "x1", "y1", "x2", "y2", "x3", "y3", "b", "(FFFFFF)Li1/d;", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "(FFFF)Li1/d;", "Ljava/util/ArrayList;", "Li1/e;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "_nodes", "", "d", "()Ljava/util/List;", "nodes", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i1.d */
/* loaded from: classes.dex */
public final class C33473d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<AbstractC33474e> _nodes = new ArrayList<>(32);

    @NotNull
    /* renamed from: a */
    public final C33473d m99249a() {
        this._nodes.add(AbstractC33474e.b.f126386c);
        return this;
    }

    @NotNull
    /* renamed from: b */
    public final C33473d m99250b(float x14, float y14, float x24, float y24, float x34, float y34) {
        this._nodes.add(new AbstractC33474e.CurveTo(x14, y14, x24, y24, x34, y34));
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final C33473d m99251c(float dx12, float dy12, float dx22, float dy22, float dx32, float dy3) {
        this._nodes.add(new AbstractC33474e.RelativeCurveTo(dx12, dy12, dx22, dy22, dx32, dy3));
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final List<AbstractC33474e> m99252d() {
        return this._nodes;
    }

    @NotNull
    /* renamed from: e */
    public final C33473d m99253e(float dx4) {
        this._nodes.add(new AbstractC33474e.RelativeHorizontalTo(dx4));
        return this;
    }

    @NotNull
    /* renamed from: f */
    public final C33473d m99254f(float x14, float y14) {
        this._nodes.add(new AbstractC33474e.LineTo(x14, y14));
        return this;
    }

    @NotNull
    /* renamed from: g */
    public final C33473d m99255g(float dx4, float dy3) {
        this._nodes.add(new AbstractC33474e.RelativeLineTo(dx4, dy3));
        return this;
    }

    @NotNull
    /* renamed from: h */
    public final C33473d m99256h(float x14, float y14) {
        this._nodes.add(new AbstractC33474e.MoveTo(x14, y14));
        return this;
    }

    @NotNull
    /* renamed from: i */
    public final C33473d m99257i(float x14, float y14, float x24, float y24) {
        this._nodes.add(new AbstractC33474e.ReflectiveCurveTo(x14, y14, x24, y24));
        return this;
    }

    @NotNull
    /* renamed from: j */
    public final C33473d m99258j(float dy3) {
        this._nodes.add(new AbstractC33474e.RelativeVerticalTo(dy3));
        return this;
    }
}
