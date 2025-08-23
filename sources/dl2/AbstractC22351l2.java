package dl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsLineItemStyle.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0013¨\u0006\u0014"}, m122960d2 = {"Ldl2/l2;", "", "Lmd3/d;", "defaultTextWeight", "Lmd3/c;", "defaultTheme", "<init>", "(Lmd3/d;Lmd3/c;)V", "textWeight", "theme", "Lmd3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd3/d;Lmd3/c;)Lmd3/a;", "Lmd3/d;", "b", "()Lmd3/d;", "Lmd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd3/c;", "Ldl2/l2$a;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.l2 */
/* loaded from: classes2.dex */
public abstract class AbstractC22351l2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC52076d defaultTextWeight;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC52075c defaultTheme;

    public /* synthetic */ AbstractC22351l2(EnumC52076d enumC52076d, EnumC52075c enumC52075c, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC52076d, enumC52075c);
    }

    @NotNull
    /* renamed from: a */
    public abstract AbstractC52073a mo65348a(EnumC52076d textWeight, EnumC52075c theme);

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC52076d getDefaultTextWeight() {
        return this.defaultTextWeight;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC52075c getDefaultTheme() {
        return this.defaultTheme;
    }

    public AbstractC22351l2(EnumC52076d enumC52076d, EnumC52075c enumC52075c) {
        this.defaultTextWeight = enumC52076d;
        this.defaultTheme = enumC52075c;
    }

    /* compiled from: PriceDetailsLineItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ldl2/l2$a;", "Ldl2/l2;", "Lmd3/d;", "textWeight", "Lmd3/c;", "theme", "<init>", "(Lmd3/d;Lmd3/c;)V", "Lmd3/a$b;", "d", "(Lmd3/d;Lmd3/c;)Lmd3/a$b;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.l2$a */
    public static final class a extends AbstractC22351l2 {
        public /* synthetic */ a(EnumC52076d enumC52076d, EnumC52075c enumC52075c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC52076d.f208148e : enumC52076d, (i14 & 2) != 0 ? EnumC52075c.f208134e : enumC52075c);
        }

        @Override // dl2.AbstractC22351l2
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC52073a.b mo65348a(EnumC52076d textWeight, EnumC52075c theme) {
            if (textWeight == null) {
                textWeight = getDefaultTextWeight();
            }
            EnumC52076d enumC52076d = textWeight;
            if (theme == null) {
                theme = getDefaultTheme();
            }
            return new AbstractC52073a.b(enumC52076d, theme, 0, null, 12, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull EnumC52076d textWeight, @NotNull EnumC52075c theme) {
            super(textWeight, theme, null);
            Intrinsics.checkNotNullParameter(textWeight, "textWeight");
            Intrinsics.checkNotNullParameter(theme, "theme");
        }
    }
}
