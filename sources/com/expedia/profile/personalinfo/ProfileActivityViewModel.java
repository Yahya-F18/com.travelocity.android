package com.expedia.profile.personalinfo;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u00050\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "", "getData", "()V", "", "Lj23/d;", "items", "setPosition", "(Ljava/util/List;)V", "", "getToolbarTitle", "()Ljava/lang/String;", "toolbarTitle", "", "getRecyclerViewSpacing", "()I", "recyclerViewSpacing", "Law3/i;", "getEgcItems", "()Law3/i;", "egcItems", "", "getLoadingFlow", "loadingFlow", "Lj23/l;", "getEgcAdapter", "()Lj23/l;", "egcAdapter", "getPositionFlow", "positionFlow", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProfileActivityViewModel extends SnackbarEventProducer {
    void getData();

    @NotNull
    C36070l getEgcAdapter();

    @NotNull
    InterfaceC5604i<List<AbstractC36062d<?>>> getEgcItems();

    @NotNull
    InterfaceC5604i<Boolean> getLoadingFlow();

    @NotNull
    InterfaceC5604i<Integer> getPositionFlow();

    int getRecyclerViewSpacing();

    @NotNull
    String getToolbarTitle();

    void setPosition(List<? extends AbstractC36062d<?>> items);
}
