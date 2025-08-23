package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarButton.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\n\u000e\u0011\fB-\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Lnd3/p;", "", "Lnd3/n;", "size", "Lnd3/a0;", "backgroundColors", "iconColors", "labelColors", "<init>", "(Lnd3/n;Lnd3/a0;Lnd3/a0;Lnd3/a0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/n;", "d", "()Lnd3/n;", "b", "Lnd3/a0;", "()Lnd3/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/p$a;", "Lnd3/p$b;", "Lnd3/p$c;", "Lnd3/p$d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.p */
/* loaded from: classes7.dex */
public abstract class AbstractC54967p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC54965n size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolbarButtonColors backgroundColors;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolbarButtonColors iconColors;

    /* renamed from: d, reason: from kotlin metadata */
    public final EGDSToolbarButtonColors labelColors;

    /* compiled from: EGDSToolBarButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnd3/p$a;", "Lnd3/p;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.p$a */
    public static final class a extends AbstractC54967p {

        /* renamed from: e */
        @NotNull
        public static final a f217449e = new a();

        public a() {
            EnumC54965n enumC54965n = EnumC54965n.f217434f;
            EGDSToolbarButtonColors eGDSToolbarButtonColors = new EGDSToolbarButtonColors(C18376R.color.toolbar__background_color, C18376R.color.toolbar__action__active__background_color);
            int i14 = C18376R.color.toolbar__action__icon__fill_color;
            EGDSToolbarButtonColors eGDSToolbarButtonColors2 = new EGDSToolbarButtonColors(i14, i14);
            int i15 = C18376R.color.toolbar__action__text_color;
            super(enumC54965n, eGDSToolbarButtonColors, eGDSToolbarButtonColors2, new EGDSToolbarButtonColors(i15, i15), null);
        }
    }

    /* compiled from: EGDSToolBarButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnd3/p$b;", "Lnd3/p;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.p$b */
    public static final class b extends AbstractC54967p {

        /* renamed from: e */
        @NotNull
        public static final b f217450e = new b();

        public b() {
            EnumC54965n enumC54965n = EnumC54965n.f217433e;
            EGDSToolbarButtonColors eGDSToolbarButtonColors = new EGDSToolbarButtonColors(C18376R.color.toolbar__background_color, C18376R.color.toolbar__action__active__background_color);
            int i14 = C18376R.color.toolbar__action__icon__fill_color;
            super(enumC54965n, eGDSToolbarButtonColors, new EGDSToolbarButtonColors(i14, i14), null, 8, null);
        }
    }

    /* compiled from: EGDSToolBarButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnd3/p$c;", "Lnd3/p;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.p$c */
    public static final class c extends AbstractC54967p {

        /* renamed from: e */
        @NotNull
        public static final c f217451e = new c();

        public c() {
            EnumC54965n enumC54965n = EnumC54965n.f217433e;
            EGDSToolbarButtonColors eGDSToolbarButtonColors = new EGDSToolbarButtonColors(C18376R.color.toolbar__overlay__action__default__background_color, C18376R.color.toolbar__overlay__action__active__background_color);
            int i14 = C18376R.color.toolbar__overlay__action__icon__fill_color;
            super(enumC54965n, eGDSToolbarButtonColors, new EGDSToolbarButtonColors(i14, i14), null, 8, null);
        }
    }

    /* compiled from: EGDSToolBarButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnd3/p$d;", "Lnd3/p;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.p$d */
    public static final class d extends AbstractC54967p {

        /* renamed from: e */
        @NotNull
        public static final d f217452e = new d();

        public d() {
            EnumC54965n enumC54965n = EnumC54965n.f217434f;
            EGDSToolbarButtonColors eGDSToolbarButtonColors = new EGDSToolbarButtonColors(C18376R.color.toolbar__overlay__action__default__background_color, C18376R.color.toolbar__overlay__action__active__background_color);
            int i14 = C18376R.color.toolbar__overlay__action__icon__fill_color;
            EGDSToolbarButtonColors eGDSToolbarButtonColors2 = new EGDSToolbarButtonColors(i14, i14);
            int i15 = C18376R.color.toolbar__overlay__action__text_color;
            super(enumC54965n, eGDSToolbarButtonColors, eGDSToolbarButtonColors2, new EGDSToolbarButtonColors(i15, i15), null);
        }
    }

    public /* synthetic */ AbstractC54967p(EnumC54965n enumC54965n, EGDSToolbarButtonColors eGDSToolbarButtonColors, EGDSToolbarButtonColors eGDSToolbarButtonColors2, EGDSToolbarButtonColors eGDSToolbarButtonColors3, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC54965n, eGDSToolbarButtonColors, eGDSToolbarButtonColors2, eGDSToolbarButtonColors3);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSToolbarButtonColors getBackgroundColors() {
        return this.backgroundColors;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolbarButtonColors getIconColors() {
        return this.iconColors;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSToolbarButtonColors getLabelColors() {
        return this.labelColors;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC54965n getSize() {
        return this.size;
    }

    public AbstractC54967p(EnumC54965n enumC54965n, EGDSToolbarButtonColors eGDSToolbarButtonColors, EGDSToolbarButtonColors eGDSToolbarButtonColors2, EGDSToolbarButtonColors eGDSToolbarButtonColors3) {
        this.size = enumC54965n;
        this.backgroundColors = eGDSToolbarButtonColors;
        this.iconColors = eGDSToolbarButtonColors2;
        this.labelColors = eGDSToolbarButtonColors3;
    }

    public /* synthetic */ AbstractC54967p(EnumC54965n enumC54965n, EGDSToolbarButtonColors eGDSToolbarButtonColors, EGDSToolbarButtonColors eGDSToolbarButtonColors2, EGDSToolbarButtonColors eGDSToolbarButtonColors3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC54965n, eGDSToolbarButtonColors, eGDSToolbarButtonColors2, (i14 & 8) != 0 ? null : eGDSToolbarButtonColors3, null);
    }
}
