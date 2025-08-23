package p43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StepIndicatorAdapterData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0001\u000e¨\u0006\u000f"}, m122960d2 = {"Lp43/b;", "", "Lp43/d;", "stepIndicatorItemData", "Lp43/e;", "viewType", "<init>", "(Lp43/d;Lp43/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp43/d;", "()Lp43/d;", "b", "Lp43/e;", "()Lp43/e;", "Lp43/b$a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p43.b */
/* loaded from: classes3.dex */
public abstract class AbstractC59473b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceViewOnClickListenerC59475d stepIndicatorItemData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC59476e viewType;

    /* compiled from: StepIndicatorAdapterData.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lp43/b$a;", "Lp43/b;", "Lp43/d;", "data", "Lp43/e;", "type", "<init>", "(Lp43/d;Lp43/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp43/d;", "getData", "()Lp43/d;", "d", "Lp43/e;", "getType", "()Lp43/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p43.b$a */
    public static final class a extends AbstractC59473b {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceViewOnClickListenerC59475d data;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final EnumC59476e type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceViewOnClickListenerC59475d data, @NotNull EnumC59476e type) {
            super(data, type, null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(type, "type");
            this.data = data;
            this.type = type;
        }
    }

    public /* synthetic */ AbstractC59473b(InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d, EnumC59476e enumC59476e, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceViewOnClickListenerC59475d, enumC59476e);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceViewOnClickListenerC59475d getStepIndicatorItemData() {
        return this.stepIndicatorItemData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC59476e getViewType() {
        return this.viewType;
    }

    public AbstractC59473b(InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d, EnumC59476e enumC59476e) {
        this.stepIndicatorItemData = interfaceViewOnClickListenerC59475d;
        this.viewType = enumC59476e;
    }
}
