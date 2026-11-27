import {useEffect, useRef} from "react";
import {useMutation, useQueryClient} from "@tanstack/react-query";
import {deleteThought} from "../services/ThoughtService.ts";
import {toast} from "react-toastify";
import * as axios from "axios";

export default function DeleteThoughtForm(prop:{isDeleting:boolean, handleDeleting:()=>void,
    deleteDetails:{name:string,id:number}}){
    const queryClient = useQueryClient()
    const dialogRef = useRef<HTMLDialogElement>(null)
    useEffect(() => {
        if (prop.isDeleting){
            dialogRef.current?.showModal();
        }
        else
            dialogRef.current?.close();
    },[prop.isDeleting])

    const deleteMutation = useMutation({
        mutationFn: (id:number) => deleteThought(id),
        onSuccess: () => {
            toast.success(`The thought ${prop.deleteDetails.name} has been successfully deleted!`)
            queryClient.invalidateQueries({queryKey:["allThoughts"], exact: false})
            prop.handleDeleting()
        },
        onError: (error) => {
            if (error instanceof Error){
                if(axios.isAxiosError(error)){
                    toast.error(error.response?.data.message);
                }else {
                    toast.error("Something went wrong");
                    console.log((error as Error).message);
                }
            }
        }
    })

    const handleDelete = (id:number) =>{
        deleteMutation.mutate(id)
    }

    return(
        <div className={"flex justify-center flex-col"}>
            <dialog ref={dialogRef} className={"m-auto backdrop:bg-black/50 bg-[#2e4285] rounded-[20px]" +
                " animate-[pop-in_0.3s_cubic-bezier(0.175,0.885,0.32,1.2)_forwards] p-5"}>
                <h1 className={"text-white"}>Are you sure you want to delete this thought
                     <b className={"text-red-600"}> {prop.deleteDetails.name}?</b></h1>
                <div className={"grid grid-cols-2 gap-x-3"}>
                    <button onClick={prop.handleDeleting}
                            className={"px-4 border-none bg-amber-800 duration-300 cursor-pointer hover:bg-amber-600 rounded-2xl"}>Close</button>
                    <button onClick={() => {
                        handleDelete(prop.deleteDetails.id)
                    }}
                            className={"px-4 border-none bg-red-700 duration-300 cursor-pointer hover:bg-red-600 rounded-2xl"} >Delete</button>
                </div>
            </dialog>
        </div>
    )
}