package com.expedia.bookings.androidcommon.presenter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntentPresenter.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0014J\u0012\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/IntentPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "handleNewState", "", "newState", "", "flags", "", "handleBack", "", "currentChild", "getNewStateIndex", "newStateId", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class IntentPresenter extends Presenter {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentPresenter(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    private final int getNewStateIndex(String newStateId) {
        ComponentName component;
        int size = this.backstack.size();
        for (int i14 = 0; i14 < size; i14++) {
            Object obj = this.backstack.get(i14);
            String className = null;
            Intent intent = obj instanceof Intent ? (Intent) obj : null;
            if (intent != null && (component = intent.getComponent()) != null) {
                className = component.getClassName();
            }
            if (Intrinsics.m123810e(className, newStateId)) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean handleBack(int flags, @NotNull Object currentChild) {
        Intrinsics.checkNotNullParameter(currentChild, "currentChild");
        if (!(currentChild instanceof Intent)) {
            return super.handleBack(flags, currentChild);
        }
        Intent intent = (Intent) currentChild;
        int intExtra = intent.getIntExtra(Constants.REQUEST, -1);
        if (!(getContext() instanceof AppCompatActivity)) {
            return true;
        }
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) context).startActivityForResult(intent, intExtra);
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public void handleNewState(@NotNull Object newState, int flags) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (!(newState instanceof Intent)) {
            super.handleNewState(newState, flags);
            return;
        }
        Intent intent = (Intent) newState;
        ComponentName component = intent.getComponent();
        String className = component != null ? component.getClassName() : null;
        if ((flags & 67108864) != 67108864) {
            int intExtra = intent.getIntExtra(Constants.REQUEST, -1);
            Context context = getContext();
            Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            ((AppCompatActivity) context).startActivityForResult(intent, intExtra);
            return;
        }
        int newStateIndex = getNewStateIndex(className);
        if (newStateIndex == -1) {
            return;
        }
        while (this.backstack.size() > newStateIndex + 1) {
            this.backstack.pop();
        }
    }
}
