package pl.safespot.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

class WorkspaceRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
) {
    fun listenGrantName(onGrantName: (String?) -> Unit): ListenerRegistration {
        return firestore.collection(WORKSPACES).document(WORKSPACE_ID).addSnapshotListener { snapshot, error ->
            if (error != null) {
                return@addSnapshotListener
            }
            onGrantName(snapshot?.get(GRANT_NAME) as? String)
        }
    }

    private companion object {
        const val WORKSPACES = "workspaces"
        const val GRANT_NAME = "grantName"
    }
}
