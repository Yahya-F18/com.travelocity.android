package p632u5;

import androidx.media3.exoplayer.source.InterfaceC4443u;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: DefaultCompositeSequenceableLoaderFactory.java */
/* renamed from: u5.e */
/* loaded from: classes.dex */
public final class C74779e implements InterfaceC74777d {
    @Override // p632u5.InterfaceC74777d
    /* renamed from: a */
    public InterfaceC4443u mo235059a(List<? extends InterfaceC4443u> list, List<List<Integer>> list2) {
        return new C74775c(list, list2);
    }

    @Override // p632u5.InterfaceC74777d
    public InterfaceC4443u empty() {
        return new C74775c(AbstractC55507l0.m172888A(), AbstractC55507l0.m172888A());
    }
}
