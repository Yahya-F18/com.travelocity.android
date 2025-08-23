package dl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dl2.AbstractC22379v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsLineItemStyle.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\nB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m122960d2 = {"Ldl2/w;", "", "Ldl2/v;", "primary", "secondary", "<init>", "(Ldl2/v;Ldl2/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldl2/v;", "()Ldl2/v;", "b", "Ldl2/w$a;", "Ldl2/w$b;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.w */
/* loaded from: classes2.dex */
public abstract class AbstractC22382w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC22379v primary;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC22379v secondary;

    /* compiled from: PriceDetailsLineItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ldl2/w$a;", "Ldl2/w;", "<init>", "()V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.w$a */
    public static final class a extends AbstractC22382w {

        /* renamed from: c */
        @NotNull
        public static final a f77385c = new a();

        public a() {
            super(AbstractC22379v.a.f77371d, AbstractC22379v.c.f77373d, null);
        }
    }

    /* compiled from: PriceDetailsLineItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ldl2/w$b;", "Ldl2/w;", "<init>", "()V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.w$b */
    public static final class b extends AbstractC22382w {

        /* renamed from: c */
        @NotNull
        public static final b f77386c = new b();

        public b() {
            super(AbstractC22379v.b.f77372d, AbstractC22379v.c.f77373d, null);
        }
    }

    public /* synthetic */ AbstractC22382w(AbstractC22379v abstractC22379v, AbstractC22379v abstractC22379v2, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22379v, abstractC22379v2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC22379v getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC22379v getSecondary() {
        return this.secondary;
    }

    public AbstractC22382w(AbstractC22379v abstractC22379v, AbstractC22379v abstractC22379v2) {
        this.primary = abstractC22379v;
        this.secondary = abstractC22379v2;
    }
}
