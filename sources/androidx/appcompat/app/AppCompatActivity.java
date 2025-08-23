package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C1701l0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.C3731a;
import androidx.core.app.C3741k;
import androidx.core.app.C3755y;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C90392z;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import p194e.InterfaceC23731b;
import p308i3.C33550h;
import p330j.AbstractC35845b;
import p695w7.C78942c;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements InterfaceC1562d, C3755y.a {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC1565g mDelegate;
    private Resources mResources;

    /* renamed from: androidx.appcompat.app.AppCompatActivity$a */
    public class C1538a implements C78942c.c {
        public C1538a() {
        }

        @Override // p695w7.C78942c.c
        @NonNull
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.getDelegate().mo4882I(bundle);
            return bundle;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatActivity$b */
    public class C1539b implements InterfaceC23731b {
        public C1539b() {
        }

        @Override // p194e.InterfaceC23731b
        public void onContextAvailable(@NonNull Context context) {
            AbstractC1565g delegate = AppCompatActivity.this.getDelegate();
            delegate.mo4867A();
            delegate.mo4874E(AppCompatActivity.this.getSavedStateRegistry().m247832b(AppCompatActivity.DELEGATE_TAG));
        }
    }

    public AppCompatActivity() {
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().m247837h(DELEGATE_TAG, new C1538a());
        addOnContextAvailableListener(new C1539b());
    }

    private void initViewTreeOwners() {
        C90393j1.m18708b(getWindow().getDecorView(), this);
        C90394k1.m18713b(getWindow().getDecorView(), this);
        C90395a.m22834b(getWindow().getDecorView(), this);
        C90392z.m4834b(getWindow().getDecorView(), this);
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo4924f(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().mo4941m(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo5005f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo5015p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i14) {
        return (T) getDelegate().mo4947p(i14);
    }

    @NonNull
    public AbstractC1565g getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AbstractC1565g.m5047n(this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC1560b getDrawerToggleDelegate() {
        return getDelegate().mo4953t();
    }

    @Override // android.app.Activity
    @NonNull
    public MenuInflater getMenuInflater() {
        return getDelegate().mo4957w();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null && C1701l0.m5750c()) {
            this.mResources = new C1701l0(this, super.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC1559a getSupportActionBar() {
        return getDelegate().mo4961z();
    }

    @Override // androidx.core.app.C3755y.a
    public Intent getSupportParentActivityIntent() {
        return C3741k.m16275a(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo4869B();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().mo4872D(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(@NonNull C3755y c3755y) {
        c3755y.m16487j(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().mo4876F();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i14, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i14, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i14, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i14, menuItem)) {
            return true;
        }
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo5008i() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i14, Menu menu) {
        return super.onMenuOpened(i14, menu);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i14, @NonNull Menu menu) {
        super.onPanelClosed(i14, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().mo4878G(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        getDelegate().mo4880H();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        getDelegate().mo4884J();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getDelegate().mo4886K();
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        C3755y c3755yM16484l = C3755y.m16484l(this);
        onCreateSupportNavigateUpTaskStack(c3755yM16484l);
        onPrepareSupportNavigateUpTaskStack(c3755yM16484l);
        c3755yM16484l.m16493q();
        try {
            C3731a.m16203a(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i14) {
        super.onTitleChanged(charSequence, i14);
        getDelegate().mo4906W(charSequence);
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public AbstractC35845b onWindowStartingSupportActionMode(@NonNull AbstractC35845b.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo5016q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int i14) {
        initViewTreeOwners();
        getDelegate().mo4893P(i14);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().mo4902U(toolbar);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i14) {
        super.setTheme(i14);
        getDelegate().mo4904V(i14);
    }

    public AbstractC35845b startSupportActionMode(@NonNull AbstractC35845b.a aVar) {
        return getDelegate().mo4908X(aVar);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo4869B();
    }

    public void supportNavigateUpTo(@NonNull Intent intent) {
        C3741k.m16279e(this, intent);
    }

    public boolean supportRequestWindowFeature(int i14) {
        return getDelegate().mo4890N(i14);
    }

    public boolean supportShouldUpRecreateTask(@NonNull Intent intent) {
        return C3741k.m16280f(this, intent);
    }

    public AppCompatActivity(int i14) {
        super(i14);
        initDelegate();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initViewTreeOwners();
        getDelegate().mo4895Q(view);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo4897R(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(@NonNull C33550h c33550h) {
    }

    public void onNightModeChanged(int i14) {
    }

    public void onPrepareSupportNavigateUpTaskStack(@NonNull C3755y c3755y) {
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public void onSupportActionModeFinished(@NonNull AbstractC35845b abstractC35845b) {
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public void onSupportActionModeStarted(@NonNull AbstractC35845b abstractC35845b) {
    }

    @Deprecated
    public void setSupportProgress(int i14) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z14) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z14) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z14) {
    }
}
