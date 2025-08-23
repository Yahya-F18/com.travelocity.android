package com.expedia.p125lx.infosite.p126di;

import ai1.C1017a;
import ci1.InterfaceC8234j;
import hh1.C32102a;
import jh1.InterfaceC36642i;
import ji1.C36671a;
import kotlin.Metadata;
import li1.InterfaceC44039i;
import org.jetbrains.annotations.NotNull;
import pi1.C60267d;
import rh1.C65442a;
import ri1.InterfaceC65477c;
import th1.InterfaceC72570c;
import uz2.C76871l;
import uz2.C76874o;
import uz2.InterfaceC76870k;
import uz2.InterfaceC76873n;
import wh1.C79470a;
import wi1.C79491a;
import yh1.InterfaceC85439g;
import yi1.InterfaceC85502k;

/* compiled from: LXInfositeModule.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H'¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H'¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H'¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/LXInfositeModule;", "", "Luz2/o;", "repo", "Luz2/n;", "bindSharedUIRepo", "(Luz2/o;)Luz2/n;", "Luz2/l;", "dataSource", "Luz2/k;", "bindSharedUIRemoteDataSource", "(Luz2/l;)Luz2/k;", "Lhh1/a;", "lxCarouselRepositoryImpl", "Ljh1/i;", "bindLXCarouselRepository", "(Lhh1/a;)Ljh1/i;", "Lai1/a;", "repositoryImpl", "Lci1/j;", "bindLXOfferRepository", "(Lai1/a;)Lci1/j;", "Lwh1/a;", "lxGalleryRepositoryImpl", "Lyh1/g;", "bindLXGalleryRepository", "(Lwh1/a;)Lyh1/g;", "Lji1/a;", "lxOverviewRepository", "Lli1/i;", "bindLXOverviewRepository", "(Lji1/a;)Lli1/i;", "Lwi1/a;", "lxStaticDetailsRepositoryImpl", "Lyi1/k;", "bindLXStaticDetailsRepository", "(Lwi1/a;)Lyi1/k;", "Lpi1/d;", "lxReviewsRepositoryImpl", "Lri1/c;", "bindLXReviewsRepository", "(Lpi1/d;)Lri1/c;", "Lrh1/a;", "lxFaqRepositoryImpl", "Lth1/c;", "bindLXFaqRepository", "(Lrh1/a;)Lth1/c;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXInfositeModule {
    @NotNull
    InterfaceC36642i bindLXCarouselRepository(@NotNull C32102a lxCarouselRepositoryImpl);

    @NotNull
    InterfaceC72570c bindLXFaqRepository(@NotNull C65442a lxFaqRepositoryImpl);

    @NotNull
    InterfaceC85439g bindLXGalleryRepository(@NotNull C79470a lxGalleryRepositoryImpl);

    @NotNull
    InterfaceC8234j bindLXOfferRepository(@NotNull C1017a repositoryImpl);

    @NotNull
    InterfaceC44039i bindLXOverviewRepository(@NotNull C36671a lxOverviewRepository);

    @NotNull
    InterfaceC65477c bindLXReviewsRepository(@NotNull C60267d lxReviewsRepositoryImpl);

    @NotNull
    InterfaceC85502k bindLXStaticDetailsRepository(@NotNull C79491a lxStaticDetailsRepositoryImpl);

    @NotNull
    InterfaceC76870k bindSharedUIRemoteDataSource(@NotNull C76871l dataSource);

    @NotNull
    InterfaceC76873n bindSharedUIRepo(@NotNull C76874o repo);
}
