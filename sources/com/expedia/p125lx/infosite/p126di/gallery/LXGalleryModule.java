package com.expedia.p125lx.infosite.p126di.gallery;

import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityImageGalleryQuery;
import xh1.C82991a;
import yh1.C85440h;
import yh1.InterfaceC85439g;
import yh1.LXGalleryDataModel;
import zh1.C87361s;

/* compiled from: LXGalleryModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/gallery/LXGalleryModule;", "", "Lxh1/a;", "lxGalleryMapper", "Lr72/b;", "Lsk/c$d;", "Lyh1/f;", "bindLXGalleryMapper", "(Lxh1/a;)Lr72/b;", "Lzh1/s;", "factory", "Landroidx/lifecycle/g1$c;", "bindViewModelFactory", "(Lzh1/s;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXGalleryModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXGalleryModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/gallery/LXGalleryModule$Companion;", "", "<init>", "()V", "Lyh1/g;", "lxGalleryRepository", "Lyh1/h;", "providesLXGalleryUseCase", "(Lyh1/g;)Lyh1/h;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C85440h providesLXGalleryUseCase(@NotNull InterfaceC85439g lxGalleryRepository) {
            Intrinsics.checkNotNullParameter(lxGalleryRepository, "lxGalleryRepository");
            return new C85440h(lxGalleryRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityImageGalleryQuery.Data, LXGalleryDataModel> bindLXGalleryMapper(@NotNull C82991a lxGalleryMapper);

    @NotNull
    C4095g1.c bindViewModelFactory(@NotNull C87361s factory);
}
