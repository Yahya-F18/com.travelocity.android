package com.expedia.p125lx.infosite.textinfo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpBreakdownInfo;
import com.expedia.p125lx.infosite.textinfo.vbp.viewmodel.LXVbpBreakdownViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: LXTextInfoIconViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR1\u0010\r\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \f*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\n0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00110\u00110\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00140\u00140\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00170\u00170\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00170\u00170\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "", "", "kotlin.jvm.PlatformType", "textStream", "Lvt3/b;", "getTextStream", "()Lvt3/b;", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpBreakdownInfo;", "vbpBreakdownInfoStream", "getVbpBreakdownInfoStream", "", "infoIconVisibilityStream", "getInfoIconVisibilityStream", "", "containerClickObserver", "getContainerClickObserver", "showDialogStream", "getShowDialogStream", "contentDescStream", "getContentDescStream", "Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", "lxVbpBreakdownViewModel$delegate", "Lkotlin/Lazy;", "getLxVbpBreakdownViewModel", "()Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", "lxVbpBreakdownViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class LXTextInfoIconViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> containerClickObserver;

    @NotNull
    private final C78332b<String> contentDescStream;

    @NotNull
    private final C78332b<Boolean> infoIconVisibilityStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    /* renamed from: lxVbpBreakdownViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxVbpBreakdownViewModel;

    @NotNull
    private final C78332b<Unit> showDialogStream;

    @NotNull
    private final C78332b<List<String>> textStream;

    @NotNull
    private final C78332b<VbpBreakdownInfo> vbpBreakdownInfoStream;

    public LXTextInfoIconViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<List<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.textStream = c78332bM246056c;
        C78332b<VbpBreakdownInfo> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.vbpBreakdownInfoStream = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.infoIconVisibilityStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.containerClickObserver = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.showDialogStream = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.contentDescStream = c78332bM246056c6;
        this.lxVbpBreakdownViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.textinfo.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXTextInfoIconViewModel.lxVbpBreakdownViewModel_delegate$lambda$0(this.f53221d);
            }
        });
        c78332bM246056c2.map(new InterfaceC88525o() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconViewModel.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(VbpBreakdownInfo vbpBreakdownInfo) {
                return Boolean.valueOf(CollectionUtils.isNotEmpty(vbpBreakdownInfo.getPrices()));
            }
        }).subscribe(c78332bM246056c3);
        c78332bM246056c4.withLatestFrom(c78332bM246056c2, (InterfaceC88513c<? super Unit, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconViewModel.2
            @Override // zs3.InterfaceC88513c
            public final VbpBreakdownInfo apply(Unit unit, VbpBreakdownInfo vbpBreakdownInfo) {
                return vbpBreakdownInfo;
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(VbpBreakdownInfo vbpBreakdownInfo) {
                LXTextInfoIconViewModel.this.getLxVbpBreakdownViewModel().getVbpBreakdownInfoStream().onNext(vbpBreakdownInfo);
                LXTextInfoIconViewModel.this.getShowDialogStream().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(List<String> list) {
                C78332b<String> contentDescStream = LXTextInfoIconViewModel.this.getContentDescStream();
                StringSource stringSource = LXTextInfoIconViewModel.this.getLxDependencySource().getStringSource();
                int i14 = C16007R.string.lx_vbp_content_desc_TEMPLATE;
                Intrinsics.m123812g(list);
                String str = (String) CollectionsKt.firstOrNull(list);
                if (str == null) {
                    str = "";
                }
                contentDescStream.onNext(stringSource.fetchWithPhrase(i14, C41076s.m123584f(TuplesKt.m122991a("vbp_text", str))));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXVbpBreakdownViewModel lxVbpBreakdownViewModel_delegate$lambda$0(LXTextInfoIconViewModel lXTextInfoIconViewModel) {
        return new LXVbpBreakdownViewModel(lXTextInfoIconViewModel.lxDependencySource.getStringSource());
    }

    @NotNull
    public final C78332b<Unit> getContainerClickObserver() {
        return this.containerClickObserver;
    }

    @NotNull
    public final C78332b<String> getContentDescStream() {
        return this.contentDescStream;
    }

    @NotNull
    public final C78332b<Boolean> getInfoIconVisibilityStream() {
        return this.infoIconVisibilityStream;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final LXVbpBreakdownViewModel getLxVbpBreakdownViewModel() {
        return (LXVbpBreakdownViewModel) this.lxVbpBreakdownViewModel.getValue();
    }

    @NotNull
    public final C78332b<Unit> getShowDialogStream() {
        return this.showDialogStream;
    }

    @NotNull
    public final C78332b<List<String>> getTextStream() {
        return this.textStream;
    }

    @NotNull
    public final C78332b<VbpBreakdownInfo> getVbpBreakdownInfoStream() {
        return this.vbpBreakdownInfoStream;
    }
}
