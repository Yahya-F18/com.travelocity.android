package k43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGSelectViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lk43/a;", "Lj23/o;", "Lk43/c;", "Lcom/eg/android/ui/components/input/UDSSelect;", "select", "<init>", "(Lcom/eg/android/ui/components/input/UDSSelect;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk43/c;)V", "d", "Lcom/eg/android/ui/components/input/UDSSelect;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k43.a */
/* loaded from: classes3.dex */
public final class C38689a extends AbstractC36073o<InterfaceC38691c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSSelect select;

    /* compiled from: EGSelectViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"k43/a$a", "Lcom/eg/android/ui/components/input/UDSSelect$a;", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "option", "", "onValueChange", "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k43.a$a */
    public static final class a implements UDSSelect.InterfaceC8895a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC38691c f149623a;

        public a(InterfaceC38691c interfaceC38691c) {
            this.f149623a = interfaceC38691c;
        }

        @Override // com.p063eg.android.p064ui.components.input.UDSSelect.InterfaceC8895a
        public void onValueChange(UDSSelect.Option option) {
            Intrinsics.checkNotNullParameter(option, "option");
            this.f149623a.onSelect(option);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38689a(@NotNull UDSSelect select) {
        super(select);
        Intrinsics.checkNotNullParameter(select, "select");
        this.select = select;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC38691c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.select.setLabel(viewModel.getLabel());
        UDSSelect.m35551j(this.select, viewModel.getOptions(), 0, 2, null);
        this.select.setError(viewModel.getHasError(), null);
        UDSSelect.Option initialSelectedOption = viewModel.getInitialSelectedOption();
        if (initialSelectedOption != null) {
            this.select.mo35552a(initialSelectedOption);
        }
        this.select.setValueChangeListener(new a(viewModel));
    }
}
