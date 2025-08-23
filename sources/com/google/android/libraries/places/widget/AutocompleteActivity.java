package com.google.android.libraries.places.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.internal.zzkp;
import com.google.android.libraries.places.internal.zzle;
import com.google.android.libraries.places.widget.internal.p154ui.AutocompleteImplFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class AutocompleteActivity extends AppCompatActivity implements PlaceSelectionListener {
    public static final int RESULT_ERROR = 2;
    private int zza;
    private int zzb;
    private boolean zzc;

    public AutocompleteActivity() {
        super(C18815R.layout.places_autocomplete_activity);
        this.zzc = false;
    }

    private final void zzc(int i14, Place place, Status status) {
        try {
            Intent intent = new Intent();
            if (place != null) {
                intent.putExtra("places/selected_place", place);
            }
            intent.putExtra("places/status", status);
            setResult(i14, intent);
            finish();
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onCreate(Bundle bundle) {
        try {
            C52609q.m165303x(Places.isInitialized(), "Places must be initialized.");
            C52609q.m165303x(getCallingActivity() != null, "Cannot find caller. startActivityForResult should be used.");
            zzle zzleVar = (zzle) C52609q.m165296q((zzle) getIntent().getParcelableExtra("places/AutocompleteOptions"));
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int iOrdinal = zzleVar.zza().ordinal();
            if (iOrdinal == 0) {
                this.zza = C18815R.layout.places_autocomplete_impl_fragment_fullscreen;
                this.zzb = C18815R.style.PlacesAutocompleteFullscreen;
            } else if (iOrdinal == 1) {
                this.zza = C18815R.layout.places_autocomplete_impl_fragment_overlay;
                this.zzb = C18815R.style.PlacesAutocompleteOverlay;
            }
            getSupportFragmentManager().m18097F1(new com.google.android.libraries.places.widget.internal.p154ui.zzc(this.zza, this, zzleVar));
            setTheme(this.zzb);
            super.onCreate(bundle);
            final AutocompleteImplFragment autocompleteImplFragment = (AutocompleteImplFragment) getSupportFragmentManager().m18174n0(C18815R.id.places_autocomplete_content);
            C52609q.m165302w(autocompleteImplFragment != null);
            autocompleteImplFragment.zza(this);
            final View viewFindViewById = findViewById(R.id.content);
            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.libraries.places.widget.zzb
                @Override // android.view.View.OnTouchListener
                public final /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.zza.zza(autocompleteImplFragment, viewFindViewById, view, motionEvent);
                }
            });
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zza
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzb(view);
                }
            });
            if (zzleVar.zzb().isEmpty()) {
                zzc(2, null, new Status(PlacesStatusCodes.INVALID_REQUEST, "Place Fields must not be empty."));
            }
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onError(@RecentlyNonNull Status status) {
        zzc(true != status.isCanceled() ? 2 : 0, null, status);
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onPlaceSelected(@RecentlyNonNull Place place) {
        zzc(-1, place, Status.RESULT_SUCCESS);
    }

    public final /* synthetic */ boolean zza(AutocompleteImplFragment autocompleteImplFragment, View view, View view2, MotionEvent motionEvent) {
        this.zzc = false;
        if (autocompleteImplFragment.getView() == null || motionEvent.getY() <= r1.getBottom()) {
            return false;
        }
        this.zzc = true;
        view.performClick();
        return true;
    }

    public final /* synthetic */ void zzb(View view) {
        if (this.zzc) {
            zzc(0, null, new Status(16));
        }
    }
}
